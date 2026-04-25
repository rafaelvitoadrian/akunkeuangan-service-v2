package com.vito.akunkeuangan.messaging.outgoing;

import lombok.Generated;
import org.springframework.stereotype.Component;

@Component
public class OutgoingVcipDsMessageSender extends AbstractVcipMessageSender{
    @Override
    public String getDestination() {
        return "dailyScheduleOutgoing";
    }

    @Generated
    public OutgoingVcipDsMessageSender() {
    }
}
