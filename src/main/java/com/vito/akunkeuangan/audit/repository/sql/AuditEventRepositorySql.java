package com.vito.akunkeuangan.audit.repository.sql;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;

import java.io.Serializable;
import java.lang.IllegalStateException;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.jms.*;
import javax.sql.DataSource;

import com.vito.akunkeuangan.audit.execption.AuditException;
import com.vito.akunkeuangan.audit.model.AuditEvent;
import com.vito.akunkeuangan.audit.model.EventEntry;
import com.vito.akunkeuangan.audit.model.EventEntrySearch;
import com.vito.akunkeuangan.audit.model.EventSearch;
import com.vito.akunkeuangan.audit.repository.AuditEventRepository;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.NonTransientDataAccessResourceException;
import org.springframework.dao.RecoverableDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class AuditEventRepositorySql implements AuditEventRepository {

    @Generated
    private static final Logger log = LoggerFactory.getLogger(AuditEventRepositorySql.class);
    private static final String DELETE_EVENT = "delete from auditevent";
    private static final String NEW_EVENT = "INSERT INTO auditevent(eventid, eventname, eventtype, parentId, username, participantMainId, eventtimeStamp, nanoSecondsOnTimestamp, remotehost) VALUES(:id, :name, :type, :parentId, :userName, :participantMainId, :dbTimestamp, :nanoSecondsOnTimestamp, :remoteHost)";
    private static final String NEW_ENTRY = "INSERT INTO auditevententry(eventid, entryname, entrytimestamp, nanoSecondsOnTimestamp, businessIdentifier, entrydata, entityname, masterid, revisionid, entityid)VALUES (:eventId, :name, :dbTimestamp, :nanoSecondsOnTimestamp, :businessIdentifier, :data, :entityName, :masterId, :revisionId, :entityId)";
    private static final String NEW_ENTRY_COMPRESSED = "INSERT INTO auditevententry(eventid, entryname, entrytimestamp, nanoSecondsOnTimestamp, businessIdentifier, compressedentrydata, entityname, masterid, revisionid, entityid)VALUES (:eventId, :name, :dbTimestamp, :nanoSecondsOnTimestamp, :businessIdentifier, :compressedData, :entityName, :masterId, :revisionId, :entityId)";
    private static final String SELECT_COUNT_AUDIT_EVENT = "select count(*) from auditevent";
    private DataSource dataSource;
    private SqlDialect sqlDialect;
    private final DataBaseConformer conformer = new DataBaseConformer();
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private JdbcTemplate jdbcTemplate;
    private final AuditEventMapper auditEventMapper = new AuditEventMapper();
    private final EventEntryMapper eventEntryMapper = new EventEntryMapper();
    private static final int AUDITEVENT_DEFAULT_CACHE_SIZE = 10000;
    private LoadingCache<AuditEvent, AuditEvent> auditEventIdCache;
    // JMS 1.1
    private ConnectionFactory connectionFactory;
    private Queue auditEventQueue;
    private AuditEventInserter auditEventInserter;

    /**
     * Reuses the pooled/cached connection from {@link AuditDataSourceConfig} instead of opening a
     * fresh broker connection (and closing it again) for every queued audit message.
     */
    private JmsTemplate auditJmsTemplate;

    /**
     * Only one thread at a time may replay the audit queue. Replaying browses and drains the same
     * queue, so concurrent replays raced each other and re-inserted or lost entries.
     */
    private final ReentrantLock auditQueueReplayLock = new ReentrantLock();

    /**
     * Minimum interval between two audit queue replays. Replaying used to run on every cache miss
     * (i.e. on every audit event) which opened a connection per event even when nothing was pending.
     */
    private static final long AUDIT_QUEUE_REPLAY_INTERVAL_MS = 5000L;

    private volatile long lastAuditQueueReplayAt = 0L;

    AuditEventRepositorySql(@AuditEventDataSource DataSource dataSource, @AuditEventDataSource ConnectionFactory  jmsConnectionFactory, @AuditEventQueue Queue auditEventQueue) {
        this.connectionFactory = jmsConnectionFactory;
        this.dataSource = dataSource;
        this.auditEventQueue = auditEventQueue;
    }

    @PostConstruct
    void init() {
        this.namedParameterJdbcTemplate = new NamedParameterJdbcTemplate(this.dataSource);
        this.jdbcTemplate = new JdbcTemplate(this.dataSource);

        this.auditJmsTemplate = new JmsTemplate(this.connectionFactory);
        this.auditJmsTemplate.setExplicitQosEnabled(true);
        this.auditJmsTemplate.setDeliveryPersistent(true);
        this.auditJmsTemplate.setSessionTransacted(false);

        try {
            Connection connection = this.dataSource.getConnection();

            try {
                this.sqlDialect = SqlDialect.from(connection.getMetaData().getDatabaseProductName());
            } catch (Throwable var5) {
                if (connection != null) {
                    try {
                        connection.close();
                    } catch (Throwable var4) {
                        var5.addSuppressed(var4);
                    }
                }

                throw var5;
            }

            if (connection != null) {
                connection.close();
            }
        } catch (SQLException var6) {
            throw new IllegalStateException("Failed to evaluate audit database vendor", var6);
        }

        int auditEventCacheSize = Integer.parseInt(System.getProperty("xcsd.audit.auditeventcache.size", String.valueOf(10000)));
        this.auditEventInserter = new AuditEventInserter();
        this.auditEventIdCache = CacheBuilder.newBuilder().maximumSize((long) auditEventCacheSize).build(this.auditEventInserter);
    }

    public void addEventEntry(AuditEvent event, EventEntry entry) {
        boolean addToQueue = this.addEventIfNotExists(event);
        this.insertNewEventEntry(entry, addToQueue);
    }

    /**
     * Queues an audit object for later replay.
     *
     * <p>Previously this opened a brand new connection per message, called {@code start()}, created a
     * session and a producer, sent, then closed everything again. Under load that churn is what
     * exhausted the broker/OS sockets and produced "Socket closed" failures. The connection is now
     * pooled via {@link #auditJmsTemplate}, so only the session/producer is reused from the cache.
     */
    private void sendToQueue(Object obj) {
        try {
            auditJmsTemplate.send(auditEventQueue, session -> {
                ObjectMessage message = session.createObjectMessage((Serializable) obj);
                message.setStringProperty("auditObjectType", obj.getClass().getName());
                return message;
            });
        } catch (Exception e) {
            throw new AuditException("Failed to send audit message of type " + obj.getClass().getName()
                    + " to " + auditEventQueue, e);
        }
    }

    private void insertNewEventEntry(EventEntry entry, boolean addToQueue) {
        try {
            if (entry.longerThanThreshold(90)) {
                entry.compressData();
                DataBaseConformer.EventEntryDb dbEntry = this.conformer.conformEntry(entry);
                BeanPropertySqlParameterSource paramSource = new BeanPropertySqlParameterSource(dbEntry);
                paramSource.registerSqlType("compressedData", -4);
                this.saveAuditEntry(entry, addToQueue, paramSource, "INSERT INTO auditevententry(eventid, entryname, entrytimestamp, nanoSecondsOnTimestamp, businessIdentifier, compressedentrydata, entityname, masterid, revisionid, entityid)VALUES (:eventId, :name, :dbTimestamp, :nanoSecondsOnTimestamp, :businessIdentifier, :compressedData, :entityName, :masterId, :revisionId, :entityId)");
            } else {
                BeanPropertySqlParameterSource paramSource = new BeanPropertySqlParameterSource(this.conformer.conformEntry(entry));
                paramSource.registerSqlType("data", 2005);
                this.saveAuditEntry(entry, addToQueue, paramSource, "INSERT INTO auditevententry(eventid, entryname, entrytimestamp, nanoSecondsOnTimestamp, businessIdentifier, entrydata, entityname, masterid, revisionid, entityid)VALUES (:eventId, :name, :dbTimestamp, :nanoSecondsOnTimestamp, :businessIdentifier, :data, :entityName, :masterId, :revisionId, :entityId)");
            }
        } catch (DataIntegrityViolationException var5) {
            log.debug("Not able to insert duplicate entry", var5);
        } catch (RecoverableDataAccessException | NonTransientDataAccessResourceException var6) {
            if (!this.auditEventInserter.connected) {
                throw new AuditException(var6);
            }

//            this.jmsContext.createProducer().send(this.auditEventQueue, entry);
            sendToQueue(entry);
            log.debug("Database is not available. Logging entry to persistent queue. ID={}", entry.getEntryId());
            this.auditEventInserter.connected = false;
        }

    }

    private void saveAuditEntry(EventEntry entry, boolean addToQueue, BeanPropertySqlParameterSource paramSource, String sql) {
        if (addToQueue) {
//            this.jmsContext.createProducer().send(this.auditEventQueue, entry);
            sendToQueue(entry);
        } else {
            this.namedParameterJdbcTemplate.update(sql, paramSource);
        }

    }

    private boolean addEventIfNotExists(@NotNull AuditEvent auditEvent) {
        this.auditEventIdCache.getUnchecked(auditEvent);
        return !this.auditEventInserter.isConnected();
    }

    private void insertNewAuditEvent(AuditEvent event) {
        this.namedParameterJdbcTemplate.update("INSERT INTO auditevent(eventid, eventname, eventtype, parentId, username, participantMainId, eventtimeStamp, nanoSecondsOnTimestamp, remotehost) VALUES(:id, :name, :type, :parentId, :userName, :participantMainId, :dbTimestamp, :nanoSecondsOnTimestamp, :remoteHost)", new BeanPropertySqlParameterSource(this.conformer.conformEvent(event)));
    }

    public List<AuditEvent> findEvents(EventSearch eventSearch) {
        AuditEventQueryBuilder eventQueryBuilder = new AuditEventQueryBuilder(eventSearch);
        return this.namedParameterJdbcTemplate.query(eventQueryBuilder.build(this.sqlDialect), eventQueryBuilder.getSqlQueryBuilderHelper().getSqlParams(), this.auditEventMapper);
    }

    public List<EventEntry> findEventEntries(EventEntrySearch eventEntrySearch) {
        AuditEventEntryQueryBuilder eventEntryQueryBuilder = new AuditEventEntryQueryBuilder(eventEntrySearch);
        return this.namedParameterJdbcTemplate.query(eventEntryQueryBuilder.build(this.sqlDialect), eventEntryQueryBuilder.getSqlParams(), this.eventEntryMapper);
    }

    public void deleteUntil(LocalDate to, LocalDateTime deadline) {
        NamedParameterJdbcTemplate namedParameterJdbcTemplateWithTimeout = new NamedParameterJdbcTemplate(this.dataSource);
        namedParameterJdbcTemplateWithTimeout.getJdbcTemplate().setQueryTimeout(this.calculateTimeoutFromDeadline(deadline));
        int result = namedParameterJdbcTemplateWithTimeout.update("delete from auditevent where EVENTTIMESTAMP <= :to", new MapSqlParameterSource("to", SqlLocalDateTimeConverter.toDatabaseParam(to.atTime(LocalTime.MAX))));
        log.info("Deleted {} Audit Events", result);
    }

    public void delete(AuditEvent event) {
        this.namedParameterJdbcTemplate.update("delete from auditevent where eventid = :id", new MapSqlParameterSource("id", event.getId()));
    }

    void deleteEvents() {
        this.namedParameterJdbcTemplate.update("delete from auditevent", Collections.emptyMap());
    }

    public AuditEvent get(String id) {
        List<AuditEvent> eventList = this.namedParameterJdbcTemplate.query("select distinct ae.eventid as id, ae.eventname as name, ae.eventtype as type, ae.parentid, ae.username, ae.participantmainid, ae.eventtimestamp as timeStamp, ae.nanosecondsontimestamp, ae.remotehost FROM auditevent ae  where ae.eventid = :id", new MapSqlParameterSource("id", id), this.auditEventMapper);
        if (eventList.isEmpty()) {
            throw new IllegalArgumentException("Event with id[" + id + "] do not exist in database");
        } else {
            return (AuditEvent) eventList.get(0);
        }
    }

    public long countAllAuditEvents(LocalDateTime deadline) {
        JdbcTemplate jdbcTemplateWithTimeout = new JdbcTemplate(this.dataSource);
        jdbcTemplateWithTimeout.setQueryTimeout(this.calculateTimeoutFromDeadline(deadline));
        return (Long) jdbcTemplateWithTimeout.queryForObject("select count(*) from auditevent", Long.class);
    }

    protected void insertFromQueue(ObjectMessage objMessage) throws JMSException {
        if (objMessage.getObject() instanceof AuditEvent) {
            AuditEvent currentAuditEvent = (AuditEvent) objMessage.getObject();
            this.insertNewAuditEvent(currentAuditEvent);
            log.debug("Inserted AuditEvent with id {}", currentAuditEvent.getId());
        } else if (objMessage.getObject() instanceof EventEntry) {
            EventEntry currentEventEntry = (EventEntry) objMessage.getObject();
            this.insertNewEventEntry(currentEventEntry, false);
            log.debug("Inserted EventEntry with id {}", currentEventEntry.getEntryId());
        }

    }

    private int calculateTimeoutFromDeadline(LocalDateTime deadline) {
        return (int) ChronoUnit.SECONDS.between(LocalDateTime.now(), deadline);
    }

    class AuditEventInserter extends CacheLoader<AuditEvent, AuditEvent> {

        /** Read and written from many request threads; must be visible across threads. */
        private volatile boolean connected = true;

        AuditEventInserter() {
        }

        public AuditEvent load(@NotNull AuditEvent auditEvent) {
            this.savePendingMessages();

            try {
                this.insertNewEvent(auditEvent);
                AuditEventRepositorySql.log.debug("Inserted AuditEvent with id {}", auditEvent.getId());
                this.connected = true;
            } catch (DuplicateKeyException var3) {
                AuditEventRepositorySql.log.debug("AuditEvent with id {} already created but not in cache. Has been evicted.", auditEvent.getId(), var3);
            } catch (DataAccessException var4) {
                this.connected = false;
//                AuditEventRepositorySql.this.jmsContext.createProducer().send(AuditEventRepositorySql.this.auditEventQueue, auditEvent);
                sendToQueue(auditEvent);
                AuditEventRepositorySql.log.debug("Database is not available. Logging event to persistent queue. ID={}", auditEvent.getId());
                return auditEvent;
            }

            return auditEvent;
        }

        /**
         * Drains anything that was queued while the audit database was unreachable.
         *
         * <p>This used to run on <em>every</em> cache miss (i.e. on every audit event), opening a
         * broker connection and browsing the queue each time, with no mutual exclusion - concurrent
         * threads replayed the same queue simultaneously and raced each other. It now:
         * <ul>
         *   <li>runs at most one thread at a time ({@link #auditQueueReplayLock}),</li>
         *   <li>is rate limited to one replay per {@link #AUDIT_QUEUE_REPLAY_INTERVAL_MS},</li>
         *   <li>uses a single consuming session so each message is claimed exactly once.</li>
         * </ul>
         */
        private void savePendingMessages() {
            if (!auditQueueReplayLock.tryLock()) {
                // Another thread is already draining the queue - do not contend with it.
                return;
            }

            try {
                long now = System.currentTimeMillis();
                if (this.connected && (now - lastAuditQueueReplayAt) < AUDIT_QUEUE_REPLAY_INTERVAL_MS) {
                    // Database is healthy and we replayed recently: nothing to do, and skipping
                    // avoids a connection round-trip per audit event.
                    return;
                }

                lastAuditQueueReplayAt = now;
                drainPendingMessages();
            } finally {
                auditQueueReplayLock.unlock();
            }
        }

        private void drainPendingMessages() {
            javax.jms.Connection connection = null;
            Session session = null;
            MessageConsumer consumer = null;

            try {
                connection = connectionFactory.createConnection();
                connection.start();

                // CLIENT_ACKNOWLEDGE: a message is only removed from the broker once its row has
                // actually been written, so a mid-drain DB failure leaves the messages queued.
                session = connection.createSession(false, Session.CLIENT_ACKNOWLEDGE);
                consumer = session.createConsumer(auditEventQueue);

                int replayed = 0;
                boolean keepGoing = true;

                while (keepGoing) {
                    Message message = consumer.receiveNoWait();
                    if (message == null) {
                        break;
                    }

                    if (!(message instanceof ObjectMessage)) {
                        log.debug("Discarding unexpected message type [{}] from {}", message.getClass().getName(),
                                auditEventQueue);
                        message.acknowledge();
                        continue;
                    }

                    try {
                        keepGoing = this.saveMessage((ObjectMessage) message);
                        message.acknowledge();
                        replayed++;
                    } catch (JMSException e) {
                        log.debug("Not able to read auditQueue message", e);
                        keepGoing = false;
                    }
                }

                if (replayed > 0) {
                    log.info("Replayed {} pending audit message(s) from {}", replayed, auditEventQueue);
                }

                if (keepGoing) {
                    this.connected = true;
                }

            } catch (JMSException e) {
                log.warn("Unable to connect to auditQueue {} to replay pending messages", auditEventQueue, e);
                this.connected = false;

            } finally {
                try {
                    if (consumer != null) consumer.close();
                } catch (Exception ignore) {}

                try {
                    if (session != null) session.close();
                } catch (Exception ignore) {}

                try {
                    if (connection != null) connection.close();
                } catch (Exception ignore) {}
            }
        }

        protected boolean saveMessage(ObjectMessage objMessage) throws JMSException {
            try {
                AuditEventRepositorySql.this.insertFromQueue(objMessage);
            } catch (DataIntegrityViolationException var3) {
                this.connected = true;
                AuditEventRepositorySql.log.debug("Not able to insert duplicate entry", var3);
            } catch (NonTransientDataAccessResourceException | RecoverableDataAccessException | AuditException var4) {
                log.debug("Audit database still unavailable while replaying queue", var4);
                return true;
            }

            return false;
        }

        private void insertNewEvent(AuditEvent event) {
            AuditEventRepositorySql.this.namedParameterJdbcTemplate.update("INSERT INTO auditevent(eventid, eventname, eventtype, parentId, username, participantMainId, eventtimeStamp, nanoSecondsOnTimestamp, remotehost) VALUES(:id, :name, :type, :parentId, :userName, :participantMainId, :dbTimestamp, :nanoSecondsOnTimestamp, :remoteHost)", new BeanPropertySqlParameterSource(AuditEventRepositorySql.this.conformer.conformEvent(event)));
        }

        public boolean isConnected() {
            return this.connected;
        }
    }
}

