package com.vito.akunkeuangan.model.integration.settlementinstruction;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SettlementParameters {

    private Boolean needsConfirmation;
    private String authorizationStatus;

    private Long id;

    private Boolean onHoldByCSD;
    private Boolean onHoldByCoSD;
    private Boolean onHoldByCsdValidation;
    private Boolean onHoldByParticipant;
    private Boolean onHoldBySystem;

    private Integer poolCounter;

    private String settlementMethod;
    private String settlementPattern;

    // getter setter
}
