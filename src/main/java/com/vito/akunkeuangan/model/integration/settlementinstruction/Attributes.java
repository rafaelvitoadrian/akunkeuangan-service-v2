package com.vito.akunkeuangan.model.integration.settlementinstruction;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Attributes {

    private Boolean needsConfirmation;
    private Long accruedInterestAmount;
    private Long amount;

    private String cashSubbalanceType;
    private String cpfMethod;

    private Long identAccountServicing;
    private Long identCashAgent;
    private Long identCounterpart;
    private Long identCsdOfCounterparty;
    private Long identCurrency;
    private Long identInstructingParty;
    private Long identInstrument;
    private Long identPaymentSystem;
    private Long identSecuritiesAccount;
    private Long identSecuritiesAccountOfCounterparty;
    private Long identSource;
    private Long identTradePriceCurrency;
    private Long identTransactionType;

    private String instructionReference;
    private String instrumentName;
    private String paymentDirection;
    private String securitiesMovement;
    private String securitiesSubbalanceType;

    private String settlementDate;
    private String tradeDate;

    private Long volume;

    // getter setter
}
