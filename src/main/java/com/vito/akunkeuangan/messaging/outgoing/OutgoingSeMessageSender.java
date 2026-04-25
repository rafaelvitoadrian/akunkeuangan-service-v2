package com.vito.akunkeuangan.messaging.outgoing;

import lombok.Generated;
import org.springframework.stereotype.Component;

@Component
public class OutgoingSeMessageSender extends AbstractVcipMessageSender{
    @Override
    public String getDestination() {
        return "settlementOutgoing";
    }

    @Generated
    public OutgoingSeMessageSender() {
    }
}
