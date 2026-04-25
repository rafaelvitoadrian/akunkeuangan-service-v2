package com.vito.akunkeuangan.messaging.outgoing.replication.replicators;

import com.vito.akun.messages.AkunKeuanganMsg;
import com.vito.akun.xemp.generated.akunkeuangan.AkunKeuangan;
import com.vito.akun.xemp.generated.akunkeuangan.AkunKeuanganCreate;
import com.vito.akun.xemp.generated.akunkeuangan.AkunKeuanganCreatedOrUpdated;
import com.vito.akun.xemp.generated.base.CRUDAction;
import com.vito.akun.xemp.utilis.XempUtils;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPersister;
import com.vito.akunkeuangan.jpa.replication.BusinessEntityReplicationRequest;
import com.vito.akunkeuangan.messaging.outgoing.OutgoingMessageSender;
import com.vito.akunkeuangan.persistence.crud.Crud;
import com.vito.vcip.messages.RefDataObjectMsg;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import javax.inject.Inject;

@Component
public class AkunKeuanganReplicator extends DeleteNcipReplicator{
    @Generated
    private static final Logger log = LoggerFactory.getLogger(AkunKeuanganReplicator.class);
    @Autowired
    private AkunKeuanganPersister persister;
    @Autowired
    private OutgoingMessageSender outgoingMessageSender;

    @EventListener
    public void replicate(BusinessEntityReplicationRequest request) {
        if (!request.getEntityClass().equals(AkunKeuanganPO.class)) {
            return;
        }

        if (request.getAction() == Crud.DELETE) {
            this.handleDelete(request);
        } else {
            AkunKeuanganPO akunKeuanganPO = (AkunKeuanganPO) this.persister.findByPrimaryKey(request.getId());
            if(akunKeuanganPO != null){
                AkunKeuangan akunKeuanganXemp = this.toAkunXemp(akunKeuanganPO);
                AkunKeuanganCreatedOrUpdated akunKeuanganCreateOrUpdate = new AkunKeuanganCreatedOrUpdated();
                akunKeuanganCreateOrUpdate.setAkunKeuangan(akunKeuanganXemp);
                if (request.getAction() == Crud.CREATE) {
                    akunKeuanganCreateOrUpdate.setAction(CRUDAction.CREATE);
                }else{
                    akunKeuanganCreateOrUpdate.setAction(CRUDAction.UPDATE);
                }
                akunKeuanganCreateOrUpdate.setHeader(this.getHeaderGenerator().generate());
                this.outgoingMessageSender.encodeAndSendRefData(akunKeuanganCreateOrUpdate);
            }
        }
    }

    protected com.vito.akun.xemp.generated.akunkeuangan.AkunKeuangan toAkunXemp(AkunKeuanganPO akunKeuangan) {
        com.vito.akun.xemp.generated.akunkeuangan.AkunKeuangan akunKeuangan1 = new com.vito.akun.xemp.generated.akunkeuangan.AkunKeuangan();
        akunKeuangan1.setAccountNumber(akunKeuangan.getAccountNumber());
        akunKeuangan1.setId(akunKeuangan.getId());
        akunKeuangan1.setName(akunKeuangan.getName());
        akunKeuangan1.setDescription(akunKeuangan.getDescription());
        akunKeuangan1.setSaldo(XempUtils.toXempBigDec(akunKeuangan.getSaldo()));
        return akunKeuangan1;
    }
    @Override
    public Class<? extends RefDataObjectMsg> handles() {
        return AkunKeuanganMsg.class;
    }
}
