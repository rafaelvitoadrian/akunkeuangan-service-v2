package com.vito.akunkeuangan.controller;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.vito.akunkeuangan.audit.model.EventEntry;
import com.vito.akunkeuangan.audit.model.EventEntrySearch;
import com.vito.akunkeuangan.audit.model.EventSearch;
import com.vito.akunkeuangan.model.business.BusinessIdentifiers;
import com.vito.akunkeuangan.persistence.audit.AuditLogService;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.util.gson.LocalDateTimeSerializer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/event")
public class AuditController {
    @Autowired
    private final AuditLogService auditLogService;

    public AuditController(AuditLogService auditLogService) {
        this.auditLogService = auditLogService;
    }

    @GetMapping("/evententries")
    public ResponseEntity<String> fetchEventEntries(
            @RequestParam("eventId") String eventId
    ) {

        String participantMainIdToUse = resolveParticipantMainId(null);

        EventEntrySearch eventEntrySearch = EventEntrySearch.builder()
                .eventID(eventId)
                .byEvent(EventSearch.builder()
                        .build())
                .build();

        List<EventEntry> eventEntries =
                auditLogService.fetchEventEntries(eventEntrySearch);

//        eventEntries = dataHistoryAuthenticator.filter(eventEntries);

        Gson gson = new GsonBuilder()
                .setDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX")
                .disableHtmlEscaping()
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeSerializer())
                .create();

        String json = gson.toJson(eventEntries);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(json);
    }

    // helper (anggap sama seperti di code lama)
    private String resolveParticipantMainId(String input) {
        return input != null ? input : "DEFAULT_PARTICIPANT";
    }

//    private String resolveParticipantMainId(String participantMainId) {
//        if (!ExecutingContext.get().isRunningAsSystem() && !ExecutingContext.get().runningAs().effectiveStakeholder().isCsd()) {
//            String currentUserParticipantMainId = BusinessIdentifiers.valueOf(ExecutingContext.get().runningAs().effectiveStakeholder());
//            if (participantMainId != null && !participantMainId.equals(currentUserParticipantMainId)) {
//                this.xcsdLogger.eventWarn("Non CSD user trying to view audit trail from other then themselves.", currentUserParticipantMainId);
//            }
//
//            return currentUserParticipantMainId;
//        } else {
//            return participantMainId;
//        }
//    }

    private LocalDateTime toLocalDateTime(String date) {
        if (null == date) {
            return null;
        } else {
            ZonedDateTime zonedDateTime = ZonedDateTime.parse(date, DateTimeFormatter.ISO_OFFSET_DATE_TIME);
            zonedDateTime = zonedDateTime.withZoneSameInstant(ZoneId.systemDefault());
            return zonedDateTime.toLocalDateTime();
        }
    }

}
