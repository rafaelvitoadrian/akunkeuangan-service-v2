package com.vito.akunkeuangan.kernel.validation;


public enum ValidationError {
    SAFE,
    DSEC,
    MINO,
    DDAT,
    MUNO,
    DQUA,
    INVL,
    NCRR,
    DMON,
    DTRD,
    SETR,
    CASH,
    DEPT,
    OTHR,
    ICAG,
    NRGN,
    MISM,
    INVM,
    REFE,
    DCAN,
    DSET,
    NRGM,
    DDEA;

    private ValidationError() {
    }

    public String getSwiftCode() {
        return this.name();
    }
}

