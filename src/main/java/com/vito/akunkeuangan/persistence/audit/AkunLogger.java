package com.vito.akunkeuangan.persistence.audit;

import com.vito.akunkeuangan.audit.model.AuditEvent;
import com.vito.akunkeuangan.audit.model.EventEntry;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.Optional;
@Component
public class AkunLogger {
    @Autowired
    private AuditLogService auditLogService;
    @Autowired
    private AuditFactory auditFactory;

    public AkunLogger() {
    }

    public void eventStart() {
        this.eventStart(Optional.empty(), Optional.empty());
    }

    public void eventStart(Optional<String> input) {
        this.eventStart(input, Optional.empty());
    }

    public void eventStart(Optional<String> data, Optional<String> businessIdentifier) {
        AuditEvent event = this.auditFactory.eventOf(ExecutingContext.get(), LocalDateTime.now());
        this.auditLogService.addEventEntry(event, this.auditFactory.entryOn(event, EventEntry.STATIC_NAME.START.name(), LocalDateTime.now(), data, businessIdentifier));
    }

    public void eventAction(String action, Optional<String> data, Optional<String> businessIdentifier) {
        AuditEvent event = this.auditFactory.eventOf(ExecutingContext.get(), LocalDateTime.now());
        this.auditLogService.addEventEntry(event, this.auditFactory.entryOn(event, action, LocalDateTime.now(), data, businessIdentifier));
    }

    public void eventSending(String data, String type) {
        AuditEvent event = this.auditFactory.eventOf(ExecutingContext.get(), LocalDateTime.now());
        this.auditLogService.addEventEntry(event, this.auditFactory.entryOn(event, EventEntry.STATIC_NAME.SENDING.name(), LocalDateTime.now(), Optional.of(data), Optional.of(type)));
    }

    public void eventReceiving(String data, Optional<String> businessIdentifier) {
        AuditEvent event = this.auditFactory.eventOf(ExecutingContext.get(), LocalDateTime.now());
        this.auditLogService.addEventEntry(event, this.auditFactory.entryOn(event, "RECEIVING", LocalDateTime.now(), Optional.of(data), businessIdentifier));
    }

    public void eventResult(String message) {
        this.eventResult(message, Optional.empty());
    }

    public void eventResult(String data, Optional<String> businessIdentifier) {
        AuditEvent event = this.auditFactory.eventOf(ExecutingContext.get(), LocalDateTime.now());
        this.auditLogService.addEventEntry(event, this.auditFactory.entryOn(event, EventEntry.STATIC_NAME.RESULT.name(), LocalDateTime.now(), Optional.ofNullable(data), businessIdentifier));
    }

    public void eventError(String data) {
        this.eventError(data, (String) null);
    }

    public AuditEvent eventError(String data, String businessIdentifier) {
        AuditEvent event = this.auditFactory.eventOf(ExecutingContext.get(), LocalDateTime.now());
        this.auditLogService.addEventEntry(event, this.auditFactory.entryOn(event, EventEntry.STATIC_NAME.ERROR.name(), LocalDateTime.now(), Optional.ofNullable(data), Optional.ofNullable(businessIdentifier)));
        return event;
    }

    public void eventWarn(String message) {
        this.eventWarn(message, (String) null);
    }

    public void eventWarn(String data, String businessIdentifier) {
        AuditEvent event = this.auditFactory.eventOf(ExecutingContext.get(), LocalDateTime.now());
        this.auditLogService.addEventEntry(event, this.auditFactory.entryOn(event, EventEntry.STATIC_NAME.WARN.name(), LocalDateTime.now(), Optional.ofNullable(data), Optional.ofNullable(businessIdentifier)));
    }

    public void eventStop(Optional<String> data) {
        AuditEvent event = this.auditFactory.eventOf(ExecutingContext.get(), LocalDateTime.now());
        this.auditLogService.addEventEntry(event, this.auditFactory.entryOn(event, EventEntry.STATIC_NAME.STOP.name(), LocalDateTime.now(), data, Optional.empty()));
    }

    public void eventStop() {
        this.eventStop(Optional.empty());
    }
}
