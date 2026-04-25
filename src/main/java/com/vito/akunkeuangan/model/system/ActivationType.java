package com.vito.akunkeuangan.model.system;

import com.vito.akunkeuangan.model.Base;

public class ActivationType extends Base implements IActivationType {
    private String typeName;

    public ActivationType() {
    }

    public ActivationType(long ident, String typeName) {
        super(ident);
        this.typeName = typeName;
    }

    public ActivationType(long ident) {
        super(ident);
    }

    public String getTypeName() {
        return this.typeName;
    }

    public boolean isDeactivated() {
        return this.getIdent() == 2L;
    }

    public boolean isActive() {
        return this.getIdent() == 1L;
    }

    public boolean isInActive() {
        return this.getIdent() == 5L;
    }

    public boolean isSuspended() {
        return this.getIdent() == 4L;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public void setIdentActivationType(long ident) {
        this.setIdent(ident);
    }

    public long getIdentActivationType() {
        return this.getIdent();
    }

    public String toString() {
        return this.getTypeName();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            if (!super.equals(o)) {
                return false;
            } else {
                boolean var10000;
                label41: {
                    ActivationType that = (ActivationType)o;
                    if (this.typeName != null) {
                        if (this.typeName.equals(that.typeName)) {
                            break label41;
                        }
                    } else if (that.typeName == null) {
                        break label41;
                    }

                    var10000 = false;
                    return var10000;
                }

                var10000 = true;
                return var10000;
            }
        } else {
            return false;
        }
    }

    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + (this.typeName != null ? this.typeName.hashCode() : 0);
        return result;
    }
}
