package com.vito.akunkeuangan.model.system;

import com.vito.akunkeuangan.model.Base;

public class RevisionState extends Base {
    private String name;

    public RevisionState() {
    }

    public RevisionState(long identRevisionState) {
        super(identRevisionState);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setIdentRevisionState(long ident) {
        this.setIdent(ident);
    }

    public long getIdentRevisionState() {
        return this.getIdent();
    }

    public String toString() {
        return this.getName();
    }
}
