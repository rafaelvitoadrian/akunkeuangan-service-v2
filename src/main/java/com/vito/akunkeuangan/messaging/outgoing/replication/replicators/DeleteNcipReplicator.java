package com.vito.akunkeuangan.messaging.outgoing.replication.replicators;

import com.vito.akun.xemp.generator.HeaderGenerator;
import com.vito.akunkeuangan.jpa.replication.BusinessEntityReplicationRequest;
import com.vito.vcip.messages.EntityOperation;
import com.vito.vcip.messages.RefDataObjectMsg;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.inject.Inject;

public abstract class DeleteNcipReplicator {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(DeleteNcipReplicator.class);
//    @Inject
//    private OutgoingNcipMessageSender outgoingNcipMessageSender;
    protected HeaderGenerator headerGenerator = new HeaderGenerator();

    protected HeaderGenerator getHeaderGenerator() {
        return headerGenerator;
    }

    protected void setHeaderGenerator(HeaderGenerator headerGenerator) {
        this.headerGenerator = headerGenerator;
    }
    public DeleteNcipReplicator() {
    }

    protected void handleDelete(BusinessEntityReplicationRequest request) {
        try {
            RefDataObjectMsg message = (RefDataObjectMsg)this.handles().getDeclaredConstructor().newInstance();
            message.setId(request.getId());
            message.setOperation(EntityOperation.DELETE);
//            this.outgoingNcipMessageSender.encodeAndSend(message, 2);
        } catch (Exception var3) {
            log.error("Could not replicate entity delete operation", var3);
        }

    }

    public abstract Class<? extends RefDataObjectMsg> handles();
}
