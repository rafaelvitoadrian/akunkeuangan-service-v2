package com.vito.akunkeuangan.model;

import java.io.Serializable;
import lombok.Generated;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public abstract class Base implements Serializable {
    public static final long KEY_NOT_SET = 0L;
    private long ident;
    private boolean needsConfirmation;
    public boolean pendingLedgerConfirmation;

    public Base() {
        this.ident = 0L;
    }

    protected Base(long ident) {
        this.ident = ident;
    }

    public long getIdent() {
        return this.ident;
    }

    public String getXmlIdentifier() {
        return Long.toString(this.ident);
    }

    public void setXmlIdentifier(String value) {
        this.ident = Long.parseLong(value);
    }

    public boolean isValid() {
        return this.ident != 0L;
    }


    public void setBusinessEntityName(String businessEntityName) {
    }

    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof Base)) {
            return false;
        } else {
            Base other = (Base)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                return this.getIdent() == other.getIdent();
            }
        }
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof Base;
    }

    @Generated
    public int hashCode() {
        boolean PRIME = true;
        int result = 1;
        long $ident = this.getIdent();
        result = result * 59 + (int)($ident >>> 32 ^ $ident);
        return result;
    }

    @Generated
    protected void setIdent(long ident) {
        this.ident = ident;
    }

    @Generated
    public void setNeedsConfirmation(boolean needsConfirmation) {
        this.needsConfirmation = needsConfirmation;
    }

    @Generated
    public boolean isNeedsConfirmation() {
        return this.needsConfirmation;
    }

    @Generated
    public boolean isPendingLedgerConfirmation() {
        return this.pendingLedgerConfirmation;
    }

    @Generated
    public void setPendingLedgerConfirmation(boolean pendingLedgerConfirmation) {
        this.pendingLedgerConfirmation = pendingLedgerConfirmation;
    }
}

