package com.vito.akunkeuangan.model.integration.settlementinstruction;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CashInstruction {

    private Boolean needsConfirmation;
    private String addresseeBic;
    private Long amount;
    private String beneficiaryAccountNumber;
    private String beneficiaryAccountType;
    private String beneficiaryInstitutionAddress;
    private String beneficiaryInstitutionBic;
    private String beneficiaryInstitutionCode;
    private String corporateActionReference;
    private String creationTime;
    private String description;
    private String endToEndReference;
    private String fedwireNumber;
    private Long id;

    private Long identAccountServicing;
    private Long identCreditInstruction;
    private Long identCreditor;
    private Long identCreditorAccount;
    private Long identCurrency;
    private Long identDebitInstruction;
    private Long identDebtor;
    private Long identDebtorAccount;
    private Long identInstructingParty;
    private Long identStandingCashInstruction;
    private Long identTriggeringSettlementInstruction;

    private String instructionType;
    private String intermediaryBic;
    private String intermediaryPaymentBank;
    private String paymentInstructionType;
    private String receiverBic;
    private String relatedReference;
    private String settlementDate;
    private String transactionRef;

}
