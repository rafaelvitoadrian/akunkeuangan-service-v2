package com.vito.akunkeuangan.model.integration.settlementinstruction;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CrossBorderDetails {

    private Boolean needsConfirmation;
    private String counterPartyFormat;
    private String counterpartBic;
    private Long id;
    private Long identExternalCounterparty;
    private Boolean relayedLinkIndicator;

    // getter setter
}
