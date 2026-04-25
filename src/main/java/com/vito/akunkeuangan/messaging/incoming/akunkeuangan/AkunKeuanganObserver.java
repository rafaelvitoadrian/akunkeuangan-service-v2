package com.vito.akunkeuangan.messaging.incoming.akunkeuangan;

import com.vito.akun.xemp.generated.akunkeuangan.AkunKeuanganCreate;
import com.vito.akunkeuangan.convert.akunkeuangan.AkunKeuanganConverter;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPersister;
import com.vito.akunkeuangan.kernel.resolver.MessageExtensionHelper;
import com.vito.akunkeuangan.messaging.incoming.AbstractXempMessageObserver;
import com.vito.akunkeuangan.messaging.incoming.XempMessageObserver;
import com.vito.akunkeuangan.messaging.incoming.util.FailedFileUploadHandler;
import com.vito.akunkeuangan.messaging.incoming.xemp.IMessageRejectHandler;
import com.vito.akunkeuangan.model.akunkeuangan.AkunKeuangan;
import com.vito.akunkeuangan.model.system.ActivationType;
import com.vito.akunkeuangan.model.system.LifecycleEntity;
import com.vito.akunkeuangan.persistence.audit.AkunLogger;
import com.vito.akunkeuangan.persistence.audit.DualLogger;
import com.vito.akunkeuangan.service.akunkeuangan.AccountIdentifierGenerator;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class AkunKeuanganObserver extends AbstractXempMessageObserver<AkunKeuanganCreate> implements XempMessageObserver<AkunKeuanganCreate> {

    @Generated
    private static final Logger log = LoggerFactory.getLogger(AkunKeuanganObserver.class);
    @Autowired
    private AccountIdentifierGenerator accountIdentifierGenerator;
    @Autowired
    private AkunKeuanganConverter akunKeuanganConverter;
    @Autowired
    private AkunKeuanganPersister akunKeuanganPersister;
    @Autowired
    private MessageExtensionHelper messageExtensionHelper;
    @Autowired
    private FailedFileUploadHandler failedFileUploadHandler;
    @Autowired
    private AkunLogger akunLogger;
    @Autowired
    private IMessageRejectHandler<AkunKeuanganCreate> messageRejectHandler;
    @Override
    public void observe(AkunKeuanganCreate msg) {
        AkunKeuangan akunKeuanganReqs = resolveAkunKeuangan(msg);
        akunKeuanganReqs.setAccountNumber(accountIdentifierGenerator.createAccountNumber(akunKeuanganReqs));
        AkunKeuanganPO hasil = akunKeuanganConverter.convert(akunKeuanganReqs);
        akunKeuanganPersister.createAkunKeuangan(hasil);
        log.debug("{} Become Effective {}",msg.toString(), LocalDate.now());
        this.messageExtensionHelper.processExtensionInformation(msg.getFileUploadDetails());
    }

    public AkunKeuangan resolveAkunKeuangan(AkunKeuanganCreate msg){
        AkunKeuangan akunKeuanganReq = new AkunKeuangan();
        akunKeuanganReq.setName(msg.getAkunKeuangan().getName());
        akunKeuanganReq.setDescription(msg.getAkunKeuangan().getDescription());
        akunKeuanganReq.setIdUser(9L);
        akunKeuanganReq.setAccountType(1L);
        LifecycleEntity lifecycleEntity = new LifecycleEntity();
        ActivationType activationType = new ActivationType();
        activationType.setIdentActivationType(1L);
        lifecycleEntity.setActivationType(activationType);
        akunKeuanganReq.setLifecycleEntity(lifecycleEntity);
        return akunKeuanganReq;
    }

    public void handleError(AkunKeuanganCreate message, Exception e) {
        try {
            if (message.hasFileUploadDetails()) {
                this.messageRejectHandler.rejectMessage(message, e);
            }
        } catch (Exception var4) {
            DualLogger.of(this.akunLogger, log).logError("rejected.incoming.message.response.failed",var4);
        }

    }

}
