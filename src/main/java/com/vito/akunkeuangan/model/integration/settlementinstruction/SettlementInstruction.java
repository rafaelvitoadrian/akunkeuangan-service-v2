package com.vito.akunkeuangan.model.integration.settlementinstruction;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SettlementInstruction {

    private Boolean needsConfirmation;
    private CashInstruction cashInstruction;
    private Leg firstLeg;
    private Leg secondLeg;
    private Long id;

    // getter setter
}
