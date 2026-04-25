package com.vito.akunkeuangan.model.integration.settlementinstruction;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Setter
@Getter
public class Leg {

    private Boolean needsConfirmation;
    private Attributes attributes;
    private Boolean bypassParticipantSuspension;
    private Object caElectionRestriction;

    private CrossBorderDetails crossBorderDetails;
    private Details details;

    private Long id;

    private List<Object> linkedInstructions;

    private SettlementParameters settlementParameters;
    private Status status;

    // getter setter
}
