package com.vito.akunkeuangan.service.transaksikeuangan.listener;

import com.vito.akunkeuangan.jpa.transaksikeuangan.SIUpdateNotification;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.util.JmsUtil;
import org.apache.activemq.command.ActiveMQObjectMessage;
import org.apache.activemq.util.ByteSequence;
import org.junit.jupiter.api.Test;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.jms.core.MessagePostProcessor;
import org.springframework.test.util.ReflectionTestUtils;

import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class SIUpdateNotificationTest {
    @Test
    void snapshotRoundTripsThroughActiveMqWithoutReadingLazyCategory() throws Exception {
        TransaksiKeuanganPO entity = spy(transaction());
        doThrow(new IllegalStateException("Lazy category must not be accessed"))
                .when(entity).getCategory();
        SIUpdateNotification snapshot = SIUpdateNotification.from(entity);
        entity.getTransactionDate().setTime(0);

        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream output = new ObjectOutputStream(bytes)) {
            output.writeObject(snapshot);
        }
        ActiveMQObjectMessage message = new ActiveMQObjectMessage();
        message.setTrustedPackages(Arrays.asList(
                "com.vito.akunkeuangan.jpa.transaksikeuangan", "java.lang", "java.util", "java.math"));
        message.setContent(new ByteSequence(bytes.toByteArray()));

        SIUpdateNotification received = (SIUpdateNotification) JmsUtil.extractMessageObject(message);
        TransaksiKeuanganPO restored = received.toTransaction();
        assertEquals(17L, restored.getId());
        assertEquals(Long.valueOf(23L), restored.getIdAkunKeuangan());
        assertEquals("SI-17", restored.getInternalreference());
        assertEquals(new BigDecimal("12500.00"), restored.getNominal());
        assertEquals(Timestamp.valueOf("2026-10-18 13:00:00.123456789"), restored.getTransactionDate());
        assertNull(restored.getCategory());
        verify(entity, never()).getCategory();

        TKUpdateNotificationRouter router = mock(TKUpdateNotificationRouter.class);
        TKUpdateNotificationListener listener = new TKUpdateNotificationListener();
        ReflectionTestUtils.setField(listener, "tkUpdateNotificationRouter", router);
        listener.onMessage(message);
        verify(router).route(argThat(entry -> entry.getId() == 17L
                && entry.getNominal().equals(new BigDecimal("12500.00"))));
        assertFalse(com.vito.akunkeuangan.server.context.ExecutingContext.exists());
    }

    @Test
    void posterSendsSnapshotInsteadOfJpaEntity() {
        JmsTemplate template = mock(JmsTemplate.class);
        new SIUpdateNotificationPoster(template).post(transaction());
        verify(template).convertAndSend(eq("siUpdateNotifications"),
                isA(SIUpdateNotification.class), any(MessagePostProcessor.class));
    }

    private TransaksiKeuanganPO transaction() {
        TransaksiKeuanganPO entry = new TransaksiKeuanganPO();
        entry.setId(17L);
        entry.setIdAkunKeuangan(23L);
        entry.setInternalreference("SI-17");
        entry.setNominal(new BigDecimal("12500.00"));
        entry.setTransactionDate(Timestamp.valueOf("2026-10-18 13:00:00.123456789"));
        return entry;
    }
}
