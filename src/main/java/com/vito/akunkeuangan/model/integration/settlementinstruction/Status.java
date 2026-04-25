package com.vito.akunkeuangan.model.integration.settlementinstruction;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Status {

    private Boolean needsConfirmation;
    private Long amountToPartialSettle;

    private Long id;

    private String matchingReference;
    private String matchingStatus;

    private Long settledAmount;
    private Long settledQuantity;

    private String settlementStatus;
    private String status;
    private String statusReason;

    // getter setter
}
