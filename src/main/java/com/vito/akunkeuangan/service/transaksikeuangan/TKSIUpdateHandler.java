package com.vito.akunkeuangan.service.transaksikeuangan;

import com.vito.akunkeuangan.config.AkunConfigurationCache;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.model.integration.settlementinstruction.*;
import com.vito.akunkeuangan.persistence.commit.CommitAction;
import com.vito.akunkeuangan.persistence.commit.CommitActionHandler;
import com.vito.akunkeuangan.server.asynchronous.AsyncExecutor;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.server.context.ExecutingUser;
import com.vito.akunkeuangan.service.transaksikeuangan.listener.SIUpdateNotificationPoster;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;

@Component
public class TKSIUpdateHandler implements CommitActionHandler,Runnable {
    private static final Logger log = LoggerFactory.getLogger(TKSIUpdateHandler.class);
    public boolean validFor(CommitAction action) {
        return action instanceof TKSIUpdateCommitAction;
    }
    @Autowired
    private AsyncExecutor asyncExecutor;
    static final Object POISON_PILL = new Object();
    @Autowired
    protected SIUpdateNotificationPoster siUpdateNotificationPoster;
    volatile BlockingQueue<Object> queue = new LinkedBlockingDeque();
    private int count = 0;
    public void handle(CommitAction commitAction) {
        TKSIUpdateCommitAction action = (TKSIUpdateCommitAction)commitAction;
        if (!action.getEntries().isEmpty()){
//            log.info("Posting TransaksiKeuangan [{}] to Engine",action.getEntries().get(0).getInternalreference());
//            SettlementInstruction settlementInstruction= createPairInstruction(action.getEntries().get(0));
//            sendInstruction(settlementInstruction);
            addToInternalQueue(action.getEntries().get(0));
        }
    }

    @Autowired
    public AkunConfigurationCache akunConfigurationCache;
    @PostConstruct
    public void init() {
        this.asyncExecutor.runInNewThread(this, "SIUpdateHandler");
    }
    private static final Long ACCOUNT_ISSUER = 1L;
    @Async
    public void sendInstruction(SettlementInstruction instruction) {
        String url = akunConfigurationCache.getSiServerUrl() + "/si/settlement-instruction/pair-create";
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

        RestTemplate restTemplate = new RestTemplate();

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
        firstAttr.setSecuritiesMovement("RECEIVE");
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

        secondAttr.setSecuritiesMovement("DELIVER");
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

    public void run() {
        log.info("Post commit SIUpdateHandler starting");

        try {
            while(true) {
                Object queueElement = this.queue.take();
                if (queueElement == POISON_PILL) {
                    log.info("Post commit SIUpdateHandler stopping");
                    return;
                }

                this.handlePendingEntries((TransaksiKeuanganPO) queueElement);
            }
        } catch (Exception var2) {
            log.warn("Stopping Post commit SIUpdateHandler by interruption", var2);
        }
    }

    private void addToInternalQueue(TransaksiKeuanganPO entries) {
        this.queue.offer(entries);
    }

    private void handlePendingEntries(TransaksiKeuanganPO queueElement) {
        try {
            this.siUpdateNotificationPoster.post(queueElement);
        } catch (Exception var3) {
            log.error("Unable to process pending list of PendingSIUpdateNotificationEntries", var3);
        }

    }
    @PreDestroy
    public void destroy() {
        this.queue.clear();
        this.queue.offer(POISON_PILL);
    }
    public static final class TKSIUpdateCommitAction implements CommitAction {
        private final List<TransaksiKeuanganPO> entries;

        @Generated
        public TKSIUpdateCommitAction(List<TransaksiKeuanganPO> entries) {
            this.entries = entries;
        }

        @Generated
        public List<TransaksiKeuanganPO> getEntries() {
            return this.entries;
        }

        @Generated
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            } else if (!(o instanceof TransaksiKeuanganPO)) {
                return false;
            } else {
                TransaksiKeuanganPO other = (TransaksiKeuanganPO)o;
                Object this$entries = this.getEntries();
//                Object other$entries = other.getEntries();
//                if (this$entries == null) {
//                    if (other$entries != null) {
//                        return false;
//                    }
//                } else if (!this$entries.equals(other$entries)) {
//                    return false;
//                }

                return true;
            }
        }

        @Generated
        public int hashCode() {
            boolean PRIME = true;
            int result = 1;
            Object $entries = this.getEntries();
            result = result * 59 + ($entries == null ? 43 : $entries.hashCode());
            return result;
        }

        @Generated
        public String toString() {
            return "SIUpdateHandler.SIUpdateCommitAction(entries=" + this.getEntries() + ")";
        }
    }
}
