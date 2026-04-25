package com.vito.akunkeuangan.convert.settlementinstruction;

import com.vito.akunkeuangan.model.integration.settlementinstruction.*;
import com.vito.se.api.message.SettlementInstructionCreateMsg;
import com.vito.se.api.message.SettlementInstructionPairCreateMsg;
import com.vito.se.messages.*;
import com.vito.se.rdm.messages.InstructionDetailsMsg;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class SettlementInstructionPairCreateConverter {

    public SettlementInstructionPairCreateMsg convert(SettlementInstruction settlementInstruction){
        SettlementInstructionPairCreateMsg settlementInstructionPairCreateMsg =
                new SettlementInstructionPairCreateMsg();
        SettlementInstructionCreateMsg settlementInstructionCreateMsg1 =
                this.convertToMsg(settlementInstruction.getFirstLeg());
        SettlementInstructionCreateMsg settlementInstructionCreateMsg2 =
                this.convertToMsg(settlementInstruction.getSecondLeg());
        settlementInstructionPairCreateMsg.setFirstLeg(settlementInstructionCreateMsg1);
        settlementInstructionPairCreateMsg.setSecondLeg(settlementInstructionCreateMsg2);
        return settlementInstructionPairCreateMsg;
    }

    public SettlementInstructionCreateMsg convertToMsg(Leg data){
        SettlementInstructionCreateMsg settlementInstructionCreateMsg = new SettlementInstructionCreateMsg();
        Attributes attributes = data.getAttributes();
//        InstructionAttributesMsg
        InstructionAttributesMsg instructionAttributesMsg = new InstructionAttributesMsg();
        instructionAttributesMsg.setCashSubbalanceType(SubbalanceType.AVAILABLE);
        instructionAttributesMsg.setCpfMethod(SICounterPerformanceMethod.NOTHING);
        instructionAttributesMsg.setIdentAccountServicing(attributes.getIdentAccountServicing());
        instructionAttributesMsg.setIdentCashAgent(attributes.getIdentCashAgent());
        instructionAttributesMsg.setIdentCounterpart(attributes.getIdentCounterpart());
        instructionAttributesMsg.setIdentCsdOfCounterparty(data.getAttributes().getIdentCsdOfCounterparty());
        instructionAttributesMsg.setIdentCurrency(data.getAttributes().getIdentCurrency());
        instructionAttributesMsg.setIdentInstructingParty(data.getAttributes().getIdentInstructingParty());
        instructionAttributesMsg.setIdentInstrument(data.getAttributes().getIdentInstrument());
        instructionAttributesMsg.setIdentPaymentSystem(data.getAttributes().getIdentPaymentSystem());
        instructionAttributesMsg.setIdentSecuritiesAccount(data.getAttributes().getIdentSecuritiesAccount());
        instructionAttributesMsg.setIdentSecuritiesAccountOfCounterparty(data.getAttributes().getIdentSecuritiesAccountOfCounterparty());
        instructionAttributesMsg.setIdentSource(data.getAttributes().getIdentSource());
        instructionAttributesMsg.setIdentTradePriceCurrency(data.getAttributes().getIdentTradePriceCurrency());
        instructionAttributesMsg.setIdentTransactionType(data.getAttributes().getIdentTransactionType());

        instructionAttributesMsg.setInstructionReference(data.getAttributes().getInstructionReference());
        instructionAttributesMsg.setInstrumentName("IDR");
        if (Objects.equals(attributes.getPaymentDirection(), "DEBIT")){
            instructionAttributesMsg.setPaymentDirection(PaymentDirection.DEBIT);
        }else if (Objects.equals(attributes.getPaymentDirection(), "CREDIT")){
            instructionAttributesMsg.setPaymentDirection(PaymentDirection.CREDIT);
        }else{
            instructionAttributesMsg.setPaymentDirection(PaymentDirection.NOT_SET);
        }

        if (Objects.equals(attributes.getSecuritiesMovement(), "RECEIVE")){
            instructionAttributesMsg.setSecuritiesMovement(SISecuritiesMovement.RECEIVE);
        }else if (Objects.equals(attributes.getSecuritiesMovement(), "DELIVER")){
            instructionAttributesMsg.setSecuritiesMovement(SISecuritiesMovement.DELIVER);
        }else{
            instructionAttributesMsg.setSecuritiesMovement(SISecuritiesMovement.NOMOVE);
        }
        instructionAttributesMsg.setSecuritiesSubbalanceType(SubbalanceType.AVAILABLE);

        instructionAttributesMsg.setSettlementDate(LocalDate.parse(LocalDate.now().toString()));
        instructionAttributesMsg.setTradeDate(LocalDate.parse(data.getAttributes().getTradeDate()));

        instructionAttributesMsg.setVolume(BigDecimal.valueOf(data.getAttributes().getVolume()));
        settlementInstructionCreateMsg.setAttributes(instructionAttributesMsg);

//        InstructionDetailsMsg
        InstructionDetailsMsg instructionDetailsMsg = new InstructionDetailsMsg();
        instructionDetailsMsg.setInterestRate(BigDecimal.valueOf(data.getDetails().getInterestRate()));
        instructionDetailsMsg.setTradeAmountCurrency(data.getDetails().getTradeAmountCurrency());
        settlementInstructionCreateMsg.setDetails(instructionDetailsMsg);

//        SettlementParametersMsg
        SettlementParametersMsg settlementParametersMsg = new SettlementParametersMsg();
        settlementParametersMsg.setOnHoldByCSD(false);
        settlementParametersMsg.setOnHoldByCoSD(false);
        settlementParametersMsg.setOnHoldByCsdValidation(false);
        settlementParametersMsg.setOnHoldByParticipant(false);
        settlementParametersMsg.setOnHoldBySystem(false);
        settlementParametersMsg.setPoolCounter(0);
        settlementParametersMsg.setSettlementMethod(SettlementMethod.BATCH_SETTLEMENT);
        settlementParametersMsg.setSettlementPattern(SettlementPattern.PATTERN_FOUR);
        settlementInstructionCreateMsg.setSettlementParameters(settlementParametersMsg);

//InstructionStatusMsg
        InstructionStatusMsg instructionStatusMsg = new InstructionStatusMsg();
        instructionStatusMsg.setMatchingStatus(MatchingStatus.UNMATCHED);
        settlementInstructionCreateMsg.setStatus(instructionStatusMsg);
        return settlementInstructionCreateMsg;
    }
}
