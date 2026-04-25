package com.vito.akunkeuangan.persistence.audit;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.inject.Inject;

import com.vito.akunkeuangan.audit.model.AuditEvent;
import com.vito.akunkeuangan.audit.model.EventEntry;
import com.vito.akunkeuangan.audit.model.EventEntrySearch;
import com.vito.akunkeuangan.audit.model.EventSearch;
import com.vito.akunkeuangan.audit.repository.AuditEventRepository;
import com.vito.akunkeuangan.server.asynchronous.CdiAsynchronous;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class AuditLogService {

    @Generated
    private static final Logger log = LoggerFactory.getLogger(AuditLogService.class);
    @Inject
    private AuditEventRepository auditEventRepository;
    private boolean isAuditEnabled = true;

    public AuditLogService() {
    }

    @PostConstruct
    void init() {
        this.isAuditEnabled = Boolean.parseBoolean(System.getProperty("xcsd.audit.enabled", "true"));
    }

    @CdiAsynchronous
    public void addEventEntry(AuditEvent event, EventEntry entry) {
        if (this.isAuditEnabled) {
            try {
                this.auditEventRepository.addEventEntry(event, entry);
            } catch (Exception var4) {
                log.error("Failed to create event[" + event + "] with entry[" + entry + "].", var4);
            }

        }
    }

    public List<AuditEvent> fetchEvents(EventSearch eventSearch) {
        ExecutingContext context = ExecutingContext.get();
        if (context.isSystemOrCSDUser()) {
            return this.auditEventRepository.findEvents(eventSearch);
        } else {
            log.warn("Non-CSD user {} attempted to fetch audited events", context.effectiveUserName());
            return Collections.emptyList();
        }
    }

    public List<EventEntry> fetchEventEntries(EventEntrySearch eventEntrySearch) {
        ExecutingContext context = ExecutingContext.get();
        if (context.isSystemOrCSDUser()) {
            return this.auditEventRepository.findEventEntries(eventEntrySearch);
        } else {
            log.warn("Non-CSD user {} attempted to fetch audited event {} entries", context.effectiveUserName(), eventEntrySearch.getEventID());
            return Collections.emptyList();
        }
    }

    public void purgeTo(LocalDate to, LocalDateTime deadline) {
        log.info("Purging audittrail to " + to);
        this.auditEventRepository.deleteUntil(to, deadline);
    }
}

