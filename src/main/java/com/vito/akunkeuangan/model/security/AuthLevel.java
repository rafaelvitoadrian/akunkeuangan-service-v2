package com.vito.akunkeuangan.model.security;

import com.vito.akunkeuangan.model.Base;
import com.vito.akunkeuangan.model.business.BusinessIdentifier;
import lombok.Generated;

public class AuthLevel extends Base implements IAuthLevel {
    private String authLevelName;

    public AuthLevel() {
    }

    public AuthLevel(long ident) {
        super(ident);
    }

    public long getIdentAuthLevel() {
        return this.getIdent();
    }

    public void setIdentAuthLevel(long identFunction) {
        this.setIdent(identFunction);
    }

    @BusinessIdentifier
    public String getAuthLevelName() {
        return this.authLevelName;
    }

    public String toString() {
        return this.authLevelName;
    }

    @Generated
    public void setAuthLevelName(String authLevelName) {
        this.authLevelName = authLevelName;
    }
}
