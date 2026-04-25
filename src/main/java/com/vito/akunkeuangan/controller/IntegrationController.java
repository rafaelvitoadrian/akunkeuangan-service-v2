package com.vito.akunkeuangan.controller;

import com.vito.akunkeuangan.config.AkunConfigurationCache;
import com.vito.akunkeuangan.convert.settlementinstruction.SettlementInstructionPairCreateConverter;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPersister;
import com.vito.akunkeuangan.kernel.settlement.SettlementKernel;
import com.vito.akunkeuangan.model.integration.settlementinstruction.*;
import com.vito.akunkeuangan.persistence.commit.TransactionObserver;
import com.vito.akunkeuangan.service.transaksikeuangan.TKSIUpdateHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/integration")
public class IntegrationController {
    private static final Logger log = LoggerFactory.getLogger(IntegrationController.class);
    @Autowired
    public AkunConfigurationCache akunConfigurationCache;
    @Autowired
    public TransaksiKeuanganPersister transaksiKeuanganPersister;
    @Autowired
    protected TransactionObserver transactionObserver;
    @Autowired
    protected SettlementKernel settlementKernel;
    @GetMapping
    public ResponseEntity<?> Check(){
        List<TransaksiKeuanganPO> transaksiKeuanganPOList =
                this.transaksiKeuanganPersister.fetchTransaksiKeuanganNotInSettlementEnggine();



        int processedBatches = 0;
        int totalBatches = transaksiKeuanganPOList.size();

        Iterator var9 = transaksiKeuanganPOList.iterator();

        while(var9.hasNext()) {
            TransaksiKeuanganPO transaksiKeuanganPO = (TransaksiKeuanganPO) var9.next();
                log.info("Start resend transaksi batch for: [" + transaksiKeuanganPO.getInternalreference() + "], [" + transaksiKeuanganPO.getTransactionDate().toString() + "]");
                ++processedBatches;
            this.transactionObserver.register(new TKSIUpdateHandler.TKSIUpdateCommitAction(List.of(transaksiKeuanganPO)));
//            SettlementInstruction settlementInstruction= createPairInstruction(transaksiKeuanganPO);
//            SettlementInstructionPairCreateConverter settlementInstructionPairCreateConverter =
//                    new SettlementInstructionPairCreateConverter();
//            settlementKernel.postSettlementInstructionPair(settlementInstructionPairCreateConverter.convert(settlementInstruction));
                log.info("Processed {} batches out of {}", processedBatches, totalBatches);
        }


        Map<String, String> error = new HashMap<>();
        error.put("size", String.valueOf(transaksiKeuanganPOList.size()));

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(error);
    }
    private static final Long ACCOUNT_ISSUER = 1L;
    public void sendInstruction(SettlementInstruction instruction) {
        String url = akunConfigurationCache.getSiServerUrl() + "/si/settlement-instruction/pair-create";

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String instructionReference = instruction.getFirstLeg().getAttributes().getInstructionReference();
        try {
            log.info("Trying to send Pair Instruction for [{}] to {}",
                    instructionReference,url);
            HttpEntity<SettlementInstruction> request =
                    new HttpEntity<>(instruction, headers);

            ResponseEntity<String> response =
                    restTemplate.postForEntity(url, request, String.class);

            log.info("Get Response [{}] for InstructionReference [{}]",response.getStatusCodeValue(),
                    instructionReference);
        } catch (org.springframework.web.client.HttpStatusCodeException ex) {
            log.info("Get Response [{}] for InstructionReference [{}]:[{}]",ex.getRawStatusCode(),instructionReference,ex.getResponseBodyAsString());
        } catch (Exception ex) {
            log.info("Get Response for InstructionReference [{}]:[{}]",instructionReference,ex.getMessage());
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

//    public SettlementInstruction createPairInstruction(TransaksiKeuanganPO transaksiKeuanganPO){
//        SettlementInstruction instruction = new SettlementInstruction();
//
//        instruction.setNeedsConfirmation(null);
//        instruction.setId(null);
//
//        /* ================= FIRST LEG ================= */
//
//        Leg firstLeg = new Leg();
//
//        Attributes firstAttr = new Attributes();
//        firstAttr.setCashSubbalanceType("AVAILABLE");
//        firstAttr.setCpfMethod("NOTHING");
//        firstAttr.setIdentAccountServicing(1L);
//        firstAttr.setIdentCashAgent(0L);
//        firstAttr.setIdentCounterpart(52L);
//        firstAttr.setIdentCsdOfCounterparty(1L);
//        firstAttr.setIdentCurrency(0L);
//        firstAttr.setIdentInstructingParty(1L);
//        firstAttr.setIdentInstrument(55L);
//        firstAttr.setIdentPaymentSystem(0L);
//        firstAttr.setIdentSecuritiesAccount(ACCOUNT_ISSUER);
////        firstAttr.setIdentSecuritiesAccountOfCounterparty(7L);
//        firstAttr.setIdentSecuritiesAccountOfCounterparty(transaksiKeuanganPO.getIdAkunKeuangan());
//        firstAttr.setIdentSource(1L);
//        firstAttr.setIdentTradePriceCurrency(0L);
//        firstAttr.setIdentTransactionType(4L);
//
//        firstAttr.setInstructionReference(transaksiKeuanganPO.getInternalreference());
//        firstAttr.setInstrumentName("IDR");
//        firstAttr.setPaymentDirection("CREDIT");
//        firstAttr.setSecuritiesMovement("DELIVER");
//        firstAttr.setSecuritiesSubbalanceType("AVAILABLE");
//
////        firstAttr.setSettlementDate("2025-09-22");
//        firstAttr.setSettlementDate(LocalDate.now().toString());
////        firstAttr.setTradeDate("2025-09-22");
//        firstAttr.setTradeDate(transaksiKeuanganPO.getTransactionDate().toLocalDateTime()
//                .toLocalDate()
//                .toString());
//
//        firstAttr.setVolume(transaksiKeuanganPO.getNominal().longValueExact());
//
//        firstLeg.setAttributes(firstAttr);
//
//        /* Details */
//
//        Details firstDetails = new Details();
//        firstDetails.setInterestRate(9);
//        firstDetails.setTradeAmountCurrency(0L);
//
//        firstLeg.setDetails(firstDetails);
//
//        /* Settlement Parameters */
//
//        SettlementParameters firstParams = new SettlementParameters();
//        firstParams.setOnHoldByCSD(false);
//        firstParams.setOnHoldByCoSD(false);
//        firstParams.setOnHoldByCsdValidation(false);
//        firstParams.setOnHoldByParticipant(false);
//        firstParams.setOnHoldBySystem(false);
//
//        firstParams.setPoolCounter(0);
//        firstParams.setSettlementMethod("RTGS");
//        firstParams.setSettlementPattern("PATTERN_FOUR");
//
//        firstLeg.setSettlementParameters(firstParams);
//
//        /* Status */
//
//        Status firstStatus = new Status();
//        firstStatus.setMatchingStatus("UNMATCHED");
//
//        firstLeg.setStatus(firstStatus);
//
//        instruction.setFirstLeg(firstLeg);
//
//        /* ================= SECOND LEG ================= */
//
//        Leg secondLeg = new Leg();
//
//        Attributes secondAttr = new Attributes();
//
//        secondAttr.setCashSubbalanceType("AVAILABLE");
//        secondAttr.setCpfMethod("NOTHING");
//
//        secondAttr.setIdentAccountServicing(52L);
//        secondAttr.setIdentCashAgent(0L);
//        secondAttr.setIdentCounterpart(1L);
//        secondAttr.setIdentCsdOfCounterparty(1L);
//        secondAttr.setIdentCurrency(0L);
//        secondAttr.setIdentInstructingParty(1L);
//        secondAttr.setIdentInstrument(55L);
//        secondAttr.setIdentPaymentSystem(0L);
////        secondAttr.setIdentSecuritiesAccount(7L);
//        secondAttr.setIdentSecuritiesAccount(transaksiKeuanganPO.getIdAkunKeuangan());
//        secondAttr.setIdentSecuritiesAccountOfCounterparty(ACCOUNT_ISSUER);
//
//        secondAttr.setIdentSource(1L);
//        secondAttr.setIdentTradePriceCurrency(0L);
//        secondAttr.setIdentTransactionType(4L);
//
//        secondAttr.setInstructionReference(transaksiKeuanganPO.getInternalreference());
//        secondAttr.setInstrumentName("IDR");
//
//        secondAttr.setPaymentDirection("DEBIT");
//
//        secondAttr.setSecuritiesMovement("RECEIVE");
//        secondAttr.setSecuritiesSubbalanceType("AVAILABLE");
//
////        secondAttr.setSettlementDate("2025-09-22");
//        secondAttr.setSettlementDate(LocalDate.now().toString());
////        secondAttr.setTradeDate("2025-09-22");
//        secondAttr.setTradeDate(transaksiKeuanganPO.getTransactionDate().toLocalDateTime()
//                .toLocalDate()
//                .toString());
//
//        secondAttr.setVolume(transaksiKeuanganPO.getNominal().longValueExact());
//
//        secondLeg.setAttributes(secondAttr);
//
//        /* Details */
//
//        Details secondDetails = new Details();
//        secondDetails.setInterestRate(9);
//        secondDetails.setTradeAmountCurrency(0L);
//
//        secondLeg.setDetails(secondDetails);
//
//        /* Settlement Parameters */
//
//        SettlementParameters secondParams = new SettlementParameters();
//
//        secondParams.setOnHoldByCSD(false);
//        secondParams.setOnHoldByCoSD(false);
//        secondParams.setOnHoldByCsdValidation(false);
//        secondParams.setOnHoldByParticipant(false);
//        secondParams.setOnHoldBySystem(false);
//
//        secondParams.setPoolCounter(0);
//        secondParams.setSettlementMethod("RTGS");
//        secondParams.setSettlementPattern("PATTERN_FOUR");
//
//        secondLeg.setSettlementParameters(secondParams);
//
//        /* Status */
//
//        Status secondStatus = new Status();
//        secondStatus.setMatchingStatus("UNMATCHED");
//
//        secondLeg.setStatus(secondStatus);
//
//        instruction.setSecondLeg(secondLeg);
//        return instruction;
//    }
}
