package com.vito.akunkeuangan.server.context;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import com.vito.akunkeuangan.audit.model.AuditEvent;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExecutingEvent implements Cloneable {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(ExecutingEvent.class);
    private static final String CLONE_NOT_SUPPORTED = "Object.clone() not supported";
    private final String id;
    private final Type type;
    private final String name;
    private final Optional<String> parent;
    private final Optional<? extends EventExtension> eventExtension;

    public static String createEventId() {
        return UUID.randomUUID().toString();
    }

    public static ExecutingEvent createWebEvent(String name, Optional<WebEventData> data) {
        return new ExecutingEvent(createEventId(), ExecutingEvent.Type.WEB_REQUEST, name, Optional.empty(), data);
    }

    public static ExecutingEvent createScheduledEvent(String name) {
        return new ExecutingEvent(createEventId(), ExecutingEvent.Type.SCHEDULED_EVENT, name, Optional.empty(), Optional.empty());
    }

    public static ExecutingEvent createSubEvent(String name, ExecutingEvent parentEvent) {
        return new ExecutingEvent(createEventId(), parentEvent.getType(), name, Optional.of(parentEvent.getId()), Optional.empty());
    }

    public static ExecutingEvent createMessageEvent(String name, Optional<JmsEventData> data) {
        return new ExecutingEvent(createEventId(), ExecutingEvent.Type.INCOMING_MESSAGE, name, Optional.empty(), data);
    }

    public static ExecutingEvent createSystemEvent(String name) {
        return new ExecutingEvent(createEventId(), ExecutingEvent.Type.SYSTEM_EVENT, name, Optional.empty(), Optional.empty());
    }

    public static ExecutingEvent from(AuditEvent event) {
        return new ExecutingEvent(event.getId(), ExecutingEvent.Type.valueOf(event.getType()), event.getName(), Optional.empty(), Optional.empty());
    }

    public ExecutingEvent clone() {
        try {
            return (ExecutingEvent)super.clone();
        } catch (CloneNotSupportedException var2) {
            log.trace("Object.clone() not supported", var2);
            return new ExecutingEvent(this.id, this.type, this.name, this.parent, this.eventExtension);
        }
    }

    @Generated
    public ExecutingEvent(String id, Type type, String name, Optional<String> parent, Optional<? extends EventExtension> eventExtension) {
        this.id = id;
        this.type = type;
        this.name = name;
        this.parent = parent;
        this.eventExtension = eventExtension;
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public Type getType() {
        return this.type;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public Optional<String> getParent() {
        return this.parent;
    }

    @Generated
    public Optional<? extends EventExtension> getEventExtension() {
        return this.eventExtension;
    }

    public static enum Type {
        WEB_REQUEST,
        INCOMING_MESSAGE,
        SCHEDULED_EVENT,
        SYSTEM_EVENT,
        DATA_MIGRATION;

        private Type() {
        }
    }

    public static class JmsEventData implements EventExtension {
        private final String jmsMessageId;
        private final String destination;

        public JmsEventData clone() {
            try {
                return (JmsEventData)super.clone();
            } catch (CloneNotSupportedException var2) {
                ExecutingEvent.log.trace("Object.clone() not supported", var2);
                return builder().jmsMessageId(this.jmsMessageId).destination(this.destination).build();
            }
        }

        @Generated
        public static JmsEventDataBuilder builder() {
            return new JmsEventDataBuilder();
        }

        @Generated
        public JmsEventData(String jmsMessageId, String destination) {
            this.jmsMessageId = jmsMessageId;
            this.destination = destination;
        }

        @Generated
        public String getJmsMessageId() {
            return this.jmsMessageId;
        }

        @Generated
        public String getDestination() {
            return this.destination;
        }

        @Generated
        public static class JmsEventDataBuilder {
            @Generated
            private String jmsMessageId;
            @Generated
            private String destination;

            @Generated
            JmsEventDataBuilder() {
            }

            @Generated
            public JmsEventDataBuilder jmsMessageId(String jmsMessageId) {
                this.jmsMessageId = jmsMessageId;
                return this;
            }

            @Generated
            public JmsEventDataBuilder destination(String destination) {
                this.destination = destination;
                return this;
            }

            @Generated
            public JmsEventData build() {
                return new JmsEventData(this.jmsMessageId, this.destination);
            }

            @Generated
            public String toString() {
                return "ExecutingEvent.JmsEventData.JmsEventDataBuilder(jmsMessageId=" + this.jmsMessageId + ", destination=" + this.destination + ")";
            }
        }
    }

    public static class WebEventData implements EventExtension {
        private final Long userApplicationId;
        private final String remoteHost;
        private final String entityCrudComment;
        private final Map<String, String> attributes;

        public WebEventData clone() {
            return new WebEventData(this.userApplicationId, this.remoteHost, this.entityCrudComment, new HashMap(this.attributes));
        }

        @Generated
        public static WebEventDataBuilder builder() {
            return new WebEventDataBuilder();
        }

        @Generated
        public WebEventData(Long userApplicationId, String remoteHost, String entityCrudComment, Map<String, String> attributes) {
            this.userApplicationId = userApplicationId;
            this.remoteHost = remoteHost;
            this.entityCrudComment = entityCrudComment;
            this.attributes = attributes;
        }

        @Generated
        public Long getUserApplicationId() {
            return this.userApplicationId;
        }

        @Generated
        public String getRemoteHost() {
            return this.remoteHost;
        }

        @Generated
        public String getEntityCrudComment() {
            return this.entityCrudComment;
        }

        @Generated
        public Map<String, String> getAttributes() {
            return this.attributes;
        }

        @Generated
        public static class WebEventDataBuilder {
            @Generated
            private Long userApplicationId;
            @Generated
            private String remoteHost;
            @Generated
            private String entityCrudComment;
            @Generated
            private Map<String, String> attributes;

            @Generated
            WebEventDataBuilder() {
            }

            @Generated
            public WebEventDataBuilder userApplicationId(Long userApplicationId) {
                this.userApplicationId = userApplicationId;
                return this;
            }

            @Generated
            public WebEventDataBuilder remoteHost(String remoteHost) {
                this.remoteHost = remoteHost;
                return this;
            }

            @Generated
            public WebEventDataBuilder entityCrudComment(String entityCrudComment) {
                this.entityCrudComment = entityCrudComment;
                return this;
            }

            @Generated
            public WebEventDataBuilder attributes(Map<String, String> attributes) {
                this.attributes = attributes;
                return this;
            }

            @Generated
            public WebEventData build() {
                return new WebEventData(this.userApplicationId, this.remoteHost, this.entityCrudComment, this.attributes);
            }

            @Generated
            public String toString() {
                return "ExecutingEvent.WebEventData.WebEventDataBuilder(userApplicationId=" + this.userApplicationId + ", remoteHost=" + this.remoteHost + ", entityCrudComment=" + this.entityCrudComment + ", attributes=" + this.attributes + ")";
            }
        }
    }

    public interface EventExtension extends Cloneable {
        EventExtension clone();
    }
}
