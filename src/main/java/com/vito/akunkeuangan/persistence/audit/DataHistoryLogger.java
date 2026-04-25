package com.vito.akunkeuangan.persistence.audit;

import java.time.LocalDateTime;
import javax.inject.Inject;

import com.vito.akunkeuangan.audit.model.AuditEvent;
import com.vito.akunkeuangan.audit.model.EventEntry;
import com.vito.akunkeuangan.jpa.system.Auditable;
import com.vito.akunkeuangan.model.business.BusinessEntities;
import com.vito.akunkeuangan.persistence.crud.Crud;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DataHistoryLogger {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(DataHistoryLogger.class);
    @Autowired
    private AuditFactory auditFactory;
    @Autowired
    private AuditLogService auditLogService;

    public DataHistoryLogger() {
    }

    public void logEntity(Object obj, Crud operation, LocalDateTime timeStamp) {
        if (BusinessEntities.isAuditableEntity(obj)) {
            AuditEvent event = this.auditFactory.eventOf(ExecutingContext.get(), timeStamp);
            EventEntry entry = this.auditFactory.dataHistoryEntryOn(event, operation, obj, timeStamp);
            this.log(event, entry);
        }
    }

    public void logEntity(Auditable obj, Crud operation, LocalDateTime timeStamp, BusinessEntities.BusinessData businessData) {
        AuditEvent event = this.auditFactory.eventOf(ExecutingContext.get(), timeStamp);
        EventEntry entry = this.auditFactory.dataHistoryEntryOn(event, operation, obj, timeStamp, businessData);
        this.log(event, entry);
    }

    private void log(AuditEvent event, EventEntry entry) {
        this.auditLogService.addEventEntry(event, entry);
    }
}

