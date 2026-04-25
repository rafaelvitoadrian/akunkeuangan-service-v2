package com.vito.akunkeuangan.messaging.incoming;

import com.vito.akun.xemp.generated.base.Header;
import com.vito.akun.xemp.generated.base.XempMessage;
import com.vito.akun.xemp.generated.settlement.SettlementConfirmation;
import com.vito.akun.xemp.generated.settlement.SettlementInstructionCreate;
import com.vito.akun.xemp.utilis.XempUtils;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.transaction.Transactional;

import com.vito.akunkeuangan.persistence.audit.AkunLogger;
import com.vito.akunkeuangan.persistence.audit.DualLogger;
import lombok.Generated;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class XempMessageHandler {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(XempMessageHandler.class);
    @Autowired
    private XempMessageHandler self;
    @Autowired
    private AkunLogger akunLogger;
    @Autowired
    private List<XempMessageObserver<? extends XempMessage>> observerBeans;

    private int delayBetweenRetryAttempts = 1000;
    private int numberOfRetryAttempts = 10;
    private Map<Class<? extends XempMessage>, List<XempMessageObserver<? extends XempMessage>>> observers;
    @PostConstruct
    public void initObservers() {
        this.observers = observerBeans.stream()
                .collect(Collectors.groupingBy(
                        o -> (Class<? extends XempMessage>) o.getMessageClass()
                ));
    }
    @Transactional(Transactional.TxType.REQUIRED)
    public void onXempMessage(XempMessage msg) {
        List<XempMessageObserver<? extends XempMessage>> observerList = this.observers.get(msg.getClass());
        if (!CollectionUtils.isEmpty(observerList)) {
            observerList.forEach(o -> handleObserver(o, msg));
        } else {
            log.info("No observer found for " + XempUtils.messageIdentifierOf(msg));
            DualLogger.of(this.akunLogger, log).logWarning("No observer found for " + XempUtils.messageIdentifierOf(msg));
        }
    }

    private void handleObserver(XempMessageObserver observer, XempMessage msg) {
        try {
            this.self.useObserver(observer, msg);
        } catch (Exception var4) {
            if (observer.shouldRetryBeforeHandlingError(msg, var4)) {
                this.retryAndHandleError(observer, msg);
            } else {
                this.handleError(observer, msg, var4);
            }
        }
    }

    private void retryAndHandleError(XempMessageObserver observer, XempMessage msg) {
        String businessMessageIdentifier = XempUtils.messageIdentifierOf(msg);
        int retryAttempt = 1;

        while(retryAttempt <= this.numberOfRetryAttempts) {
            try {
                Thread.sleep((long)this.delayBetweenRetryAttempts);
                this.self.useObserver(observer, msg);
                break;
            } catch (Exception var6) {
                log.info("Failed to process [{}] on retry attempt [{}/{}]", new Object[]{businessMessageIdentifier, retryAttempt, this.numberOfRetryAttempts, var6});
                if (retryAttempt == this.numberOfRetryAttempts || !observer.shouldRetryBeforeHandlingError(msg, var6)) {
                    this.handleError(observer, msg, var6);
                    break;
                }

                ++retryAttempt;
            }
        }

    }

    private String getReference(XempMessage msg) {
        if (msg instanceof SettlementInstructionCreate) {
            return ((SettlementInstructionCreate)msg).getSettlementInstruction().getInstructionReference();
        } else {
            return msg instanceof SettlementConfirmation ? ((SettlementConfirmation)msg).getSettlementInstructionReference() : "";
        }
    }

    @Transactional(Transactional.TxType.REQUIRES_NEW)
    public void handleError(XempMessageObserver observer, XempMessage msg, Exception e) {
        String errorMsg = String.format("Failed to observe[message: %s, reference: %s, observer: %s]", XempUtils.messageIdentifierOf(msg), this.getReference(msg), observer.getClass().getName());
        this.akunLogger.eventError(errorMsg + " due to: " + ExceptionUtils.getMessage(e),
                (String)Optional.ofNullable(msg.getHeader()).map(Header::getBusinessMessageIdentifier).orElse(""));
        observer.handleError(msg, e);
    }


    @Transactional(Transactional.TxType.REQUIRES_NEW)
    public void useObserver(XempMessageObserver observer, XempMessage msg) {
        log.debug("Received Xemp message of class {}, businessMessageIdentifier={}, sender={}, reference={}", new Object[]{msg.getClass(), XempUtils.messageIdentifierOf(msg), XempUtils.getSender(msg), this.getReference(msg)});
        observer.observe(msg);
    }
}
