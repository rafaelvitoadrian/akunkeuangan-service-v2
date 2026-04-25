package com.vito.akunkeuangan.model.integration.settlementinstruction;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Details {

    private Boolean needsConfirmation;
    private String cashAccount;
    private String cashAgent;

    private Long id;

    private Long identFileUploadEntry;
    private Long identGeneratedReason;
    private Long identSettlingCapacity;
    private Long identTransferType;

    private Integer interestRate;

    private Long tradeAmountCurrency;

    private String tradeTime;

    // getter setter
}
