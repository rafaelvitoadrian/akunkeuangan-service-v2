package com.vito.akunkeuangan.messaging.outgoing;

import lombok.Generated;
import org.springframework.stereotype.Component;

@Component
public class OutgoingMessageSender extends AbstractXempMessageSender {
    @Override
    public String getDestination() {
        return "swiftOutgoing";
    }

    @Generated
    public OutgoingMessageSender() {
    }
}
