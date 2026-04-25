package com.vito.akunkeuangan.service.transaksikeuangan.listener;

import com.google.common.collect.Maps;
import com.vito.akunkeuangan.convert.settlementinstruction.SettlementInstructionPairCreateConverter;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.jpa.user.UserPersister;
import com.vito.akunkeuangan.kernel.settlement.SettlementKernel;
import com.vito.akunkeuangan.messaging.outgoing.OutgoingSeMessageSender;
import com.vito.akunkeuangan.model.integration.settlementinstruction.*;
import com.vito.akunkeuangan.persistence.audit.AkunLogger;
import com.vito.akunkeuangan.persistence.audit.DualLogger;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.util.SpringContext;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;

public class SIUpdateWorker implements Runnable{
    @Generated
    private static final Logger log = LoggerFactory.getLogger(SIUpdateWorker.class);
    static final Object POISON_PILL = new Object();
    volatile BlockingQueue<Object> workQueue = new LinkedBlockingDeque();
    private volatile Map<Long, Long> failedNotifications = Maps.newHashMap();
    private AkunLogger akunLogger;
    @Override
    public void run() {
        log.info("Starting {}", this.getName());

        while(true) {
            TransaksiKeuanganPO notification = null;

            try {
                Object queueElement = this.workQueue.take();
                if (queueElement == POISON_PILL) {
                    log.info("Stopping {}", this.getName());
                    break;
                }

                notification = (TransaksiKeuanganPO)queueElement;
                this.processNotification(notification);
            } catch (Exception var8) {
//                DualLogger.of(this.akunLogger, log).logError("Failed to handle SI update notification " + this.identifierOf(notification), this.identifierOf(notification), var8);
//                this.onNotificationFailed(notification, var8);
            } finally {
                ExecutingContext.clear();
            }
        }
    }

    private void processNotification(TransaksiKeuanganPO notification) {
        log.info("Posting TransaksiKeuangan [{}] to Engine",notification.getInternalreference());
        SettlementInstruction settlementInstruction= createPairInstruction(notification);
//        sendInstruction(settlementInstruction);
        SettlementInstructionPairCreateConverter settlementInstructionPairCreateConverter =
                new SettlementInstructionPairCreateConverter();
        SpringContext.getBean(SettlementKernel.class)
                .postSettlementInstructionPair(settlementInstructionPairCreateConverter.convert(settlementInstruction));
    }

    public String getName() {
        return this.workerName;
    }
    public SIUpdateWorker(int threadIdx, AkunLogger akunLogger) {
        this.akunLogger = akunLogger;
        String var10001 = this.getClass().getSimpleName();
        this.workerName = var10001 + "-" + threadIdx;
    }
    private String workerName;
    public long getThreadId() {
        return Thread.currentThread().getId();
    }

    public void shutDown() {
        this.workQueue.clear();
        this.workQueue.offer(POISON_PILL);
    }
    public void enqueue(TransaksiKeuanganPO transaksiKeuanganPO) {

        try {
            log.debug("Adding SIUpdateNotificationEntry SI:[{}] Log:{} to work queue",
                    new Object[]{transaksiKeuanganPO.getInternalreference(),
                            transaksiKeuanganPO.getIdAkunKeuangan()});
            this.workQueue.put(transaksiKeuanganPO);
//            log.info("Queue Size {}",this.workQueue.);
        } catch (Exception var3) {
            throw new RuntimeException("Failed to add to work queue " + transaksiKeuanganPO, var3);
        }
    }

    public void clearQueue() {
        this.workQueue.clear();
    }

    private static final Long ACCOUNT_ISSUER = 1L;
    @Async
    public void sendInstruction(SettlementInstruction instruction) {
        String url = "http://localhost:9091/si/settlement-instruction/pair-create";
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(100);
        factory.setReadTimeout(100);

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        ExecutingContext executingContext = ExecutingContext.get();
        if (executingContext != null){
            UserPO executingUser = executingContext.executingUser().get().getAuthenticatedUser();
            headers.add("user", executingUser.getEmail());
            headers.add("roles", "USER:USER");
            headers.add("filter",
                    "Participant:" + executingContext.effectiveUserName() +
                            ",EffectiveUserIdent:" + executingContext.effectiveUserIdent() +
                            ",EffectiveUserAccountIdent:" + executingContext.effectiveUserIdent() +
                            ",EffectivePermissionProfileIdent:" + executingContext.effectiveUserIdent() +
                            ",IsAdmin:" + executingContext.isRunningAsSystem()
            );
        }

        headers.setContentType(MediaType.APPLICATION_JSON);
        String instructionReference = instruction.getFirstLeg().getAttributes().getInstructionReference();
        try {
            log.debug("Trying to send Pair Instruction for [{}] to {}",
                    instructionReference,url);
            HttpEntity<SettlementInstruction> request =
                    new HttpEntity<>(instruction, headers);

            ResponseEntity<String> response =
                    restTemplate.postForEntity(url, request, String.class);

            log.debug("Get Response [{}] for InstructionReference [{}]",response.getStatusCodeValue(),
                    instructionReference);
        } catch (org.springframework.web.client.HttpStatusCodeException ex) {
            log.warn("Get Response [{}] for InstructionReference [{}]:[{}]",ex.getRawStatusCode(),instructionReference,
                    ex.getResponseBodyAsString());
        } catch (Exception ex) {
            log.warn("Get Response for InstructionReference [{}]:[{}]",instructionReference,ex.getMessage());
        }
    }
    public SettlementInstruction createPairInstruction(TransaksiKeuanganPO transaksiKeuanganPO){
        SettlementInstruction instruction = new SettlementInstruction();

        instruction.setNeedsConfirmation(null);
        instruction.setId(null);

        /* ================= FIRST LEG ================= */

        Leg firstLeg = new Leg();

        Attributes firstAttr = new Attributes();
        firstAttr.setCashSubbalanceType("AVAILABLE");
        firstAttr.setCpfMethod("NOTHING");
        firstAttr.setIdentAccountServicing(1L);
        firstAttr.setIdentCashAgent(0L);
        firstAttr.setIdentCounterpart(52L);
        firstAttr.setIdentCsdOfCounterparty(1L);
        firstAttr.setIdentCurrency(0L);
        firstAttr.setIdentInstructingParty(1L);
        firstAttr.setIdentInstrument(55L);
        firstAttr.setIdentPaymentSystem(0L);
        firstAttr.setIdentSecuritiesAccount(ACCOUNT_ISSUER);
//        firstAttr.setIdentSecuritiesAccountOfCounterparty(7L);
        firstAttr.setIdentSecuritiesAccountOfCounterparty(transaksiKeuanganPO.getIdAkunKeuangan());
        firstAttr.setIdentSource(1L);
        firstAttr.setIdentTradePriceCurrency(0L);
        firstAttr.setIdentTransactionType(4L);

        firstAttr.setInstructionReference(transaksiKeuanganPO.getInternalreference());
        firstAttr.setInstrumentName("IDR");
        firstAttr.setPaymentDirection("CREDIT");
        firstAttr.setSecuritiesMovement("DELIVER");
        firstAttr.setSecuritiesSubbalanceType("AVAILABLE");

//        firstAttr.setSettlementDate("2025-09-22");
        firstAttr.setSettlementDate(LocalDate.now().toString());
//        firstAttr.setTradeDate("2025-09-22");
        firstAttr.setTradeDate(transaksiKeuanganPO.getTransactionDate().toLocalDateTime()
                .toLocalDate()
                .toString());

        firstAttr.setVolume(transaksiKeuanganPO.getNominal().longValueExact());

        firstLeg.setAttributes(firstAttr);

        /* Details */

        Details firstDetails = new Details();
        firstDetails.setInterestRate(9);
        firstDetails.setTradeAmountCurrency(0L);

        firstLeg.setDetails(firstDetails);

        /* Settlement Parameters */

        SettlementParameters firstParams = new SettlementParameters();
        firstParams.setOnHoldByCSD(false);
        firstParams.setOnHoldByCoSD(false);
        firstParams.setOnHoldByCsdValidation(false);
        firstParams.setOnHoldByParticipant(false);
        firstParams.setOnHoldBySystem(false);

        firstParams.setPoolCounter(0);
        firstParams.setSettlementMethod("RTGS");
        firstParams.setSettlementPattern("PATTERN_FOUR");

        firstLeg.setSettlementParameters(firstParams);

        /* Status */

        Status firstStatus = new Status();
        firstStatus.setMatchingStatus("UNMATCHED");

        firstLeg.setStatus(firstStatus);

        instruction.setFirstLeg(firstLeg);

        /* ================= SECOND LEG ================= */

        Leg secondLeg = new Leg();

        Attributes secondAttr = new Attributes();

        secondAttr.setCashSubbalanceType("AVAILABLE");
        secondAttr.setCpfMethod("NOTHING");

        secondAttr.setIdentAccountServicing(52L);
        secondAttr.setIdentCashAgent(0L);
        secondAttr.setIdentCounterpart(1L);
        secondAttr.setIdentCsdOfCounterparty(1L);
        secondAttr.setIdentCurrency(0L);
        secondAttr.setIdentInstructingParty(1L);
        secondAttr.setIdentInstrument(55L);
        secondAttr.setIdentPaymentSystem(0L);
//        secondAttr.setIdentSecuritiesAccount(7L);
        secondAttr.setIdentSecuritiesAccount(transaksiKeuanganPO.getIdAkunKeuangan());
        secondAttr.setIdentSecuritiesAccountOfCounterparty(ACCOUNT_ISSUER);

        secondAttr.setIdentSource(1L);
        secondAttr.setIdentTradePriceCurrency(0L);
        secondAttr.setIdentTransactionType(4L);

        secondAttr.setInstructionReference(transaksiKeuanganPO.getInternalreference());
        secondAttr.setInstrumentName("IDR");

        secondAttr.setPaymentDirection("DEBIT");

        secondAttr.setSecuritiesMovement("RECEIVE");
        secondAttr.setSecuritiesSubbalanceType("AVAILABLE");

//        secondAttr.setSettlementDate("2025-09-22");
        secondAttr.setSettlementDate(LocalDate.now().toString());
//        secondAttr.setTradeDate("2025-09-22");
        secondAttr.setTradeDate(transaksiKeuanganPO.getTransactionDate().toLocalDateTime()
                .toLocalDate()
                .toString());

        secondAttr.setVolume(transaksiKeuanganPO.getNominal().longValueExact());

        secondLeg.setAttributes(secondAttr);

        /* Details */

        Details secondDetails = new Details();
        secondDetails.setInterestRate(9);
        secondDetails.setTradeAmountCurrency(0L);

        secondLeg.setDetails(secondDetails);

        /* Settlement Parameters */

        SettlementParameters secondParams = new SettlementParameters();

        secondParams.setOnHoldByCSD(false);
        secondParams.setOnHoldByCoSD(false);
        secondParams.setOnHoldByCsdValidation(false);
        secondParams.setOnHoldByParticipant(false);
        secondParams.setOnHoldBySystem(false);

        secondParams.setPoolCounter(0);
        secondParams.setSettlementMethod("RTGS");
        secondParams.setSettlementPattern("PATTERN_FOUR");

        secondLeg.setSettlementParameters(secondParams);

        /* Status */

        Status secondStatus = new Status();
        secondStatus.setMatchingStatus("UNMATCHED");

        secondLeg.setStatus(secondStatus);

        instruction.setSecondLeg(secondLeg);
        return instruction;
    }
}
