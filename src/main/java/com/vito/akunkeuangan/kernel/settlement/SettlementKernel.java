package com.vito.akunkeuangan.kernel.settlement;

import com.vito.akunkeuangan.messaging.outgoing.OutgoingSeMessageSender;
import com.vito.se.api.message.SettlementInstructionCreateMsg;
import com.vito.se.api.message.SettlementInstructionPairCreateMsg;
import com.vito.vmh.message.registry.ProcessingChannel;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class SettlementKernel {
    @Autowired
    private OutgoingSeMessageSender seMessageSender;
    @Generated
    private static final Logger log = LoggerFactory.getLogger(SettlementKernel.class);
    public void postSettlementInstruction(SettlementInstructionCreateMsg si) {
        log.info("Posting settlement instruction: [{}] to SI intake", si.getAttributes().getInstructionReference());
        si.setProcessingChannel(ProcessingChannel.SI_ROUTER);
        si.getMessageHeader().setMessageTimestamp(LocalDateTime.now());
        this.seMessageSender.encodeAndSend(si);
    }

    public void postSettlementInstructionPair(SettlementInstructionPairCreateMsg pair) {
        log.info("Posting settlement instructions: [{}, {}] to SI intake", pair.getFirstLeg().getAttributes().getInstructionReference(), pair.getSecondLeg().getAttributes().getInstructionReference());
        pair.setProcessingChannel(ProcessingChannel.SI_ROUTER);
        pair.getMessageHeader().setMessageTimestamp(LocalDateTime.now());
        this.seMessageSender.encodeAndSend(pair);
    }
}
