package com.vito.akunkeuangan.audit.repository;

import com.vito.akunkeuangan.audit.model.AuditEvent;
import com.vito.akunkeuangan.audit.model.EventEntry;
import com.vito.akunkeuangan.audit.model.EventEntrySearch;
import com.vito.akunkeuangan.audit.model.EventSearch;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
/**
 *
 * @author Vito
 */
public interface AuditEventRepository {
    void addEventEntry(AuditEvent var1, EventEntry var2);

    List<AuditEvent> findEvents(EventSearch var1);

    List<EventEntry> findEventEntries(EventEntrySearch var1);

    void deleteUntil(LocalDate var1, LocalDateTime var2);
}
