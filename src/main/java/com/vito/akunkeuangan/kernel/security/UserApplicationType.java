package com.vito.akunkeuangan.kernel.security;

public enum UserApplicationType {
    ATD(1L),
    IHD(2L),
    TE2ATEBridge(4L),
    ECVNA_GW(5L),
    DAMManager(6L),
    BankGateway(7L),
    CCS(8L),
    CMSDataDownloader(9L),
    ECHManager(10L),
    ClickGateway(11L),
    ConsolidatedRiskSystem(12L),
    CSDReports(13L),
    GeniumGateway(14L);

    private long value;

    private UserApplicationType(long value) {
        this.value = value;
    }

    public static UserApplicationType getUserApplicationType(long identUserApplication) {
        UserApplicationType[] var2 = values();
        int var3 = var2.length;

        for(int var4 = 0; var4 < var3; ++var4) {
            UserApplicationType userApplicationType = var2[var4];
            if (userApplicationType.value() == identUserApplication) {
                return userApplicationType;
            }
        }

        throw new RuntimeException("unsopperted.user.applications.with.ident");
    }

    public long value() {
        return this.value;
    }
}

