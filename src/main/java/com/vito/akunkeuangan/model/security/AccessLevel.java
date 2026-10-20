package com.vito.akunkeuangan.model.security;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

import com.vito.akunkeuangan.jpa.security.IAccessLevel;
import com.vito.akunkeuangan.model.Base;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessIdentifier;
import org.jetbrains.annotations.NotNull;

@BusinessEntity("AccessLevel")
public class AccessLevel extends Base implements Comparable, IAccessLevel {
    private String accessLevelName;

    public AccessLevel() {
    }

    public AccessLevel(long ident) {
        super(ident);
    }

    public long getIdentAccessLevel() {
        return this.getIdent();
    }

    public void setIdentAccessLevel(long identFunction) {
        this.setIdent(identFunction);
    }

    @BusinessIdentifier
    public String getAccessLevelName() {
        return this.accessLevelName;
    }

    public void setAccessLevelName(String accessLevelName) {
        this.accessLevelName = accessLevelName;
    }

    public boolean equals(Object o) {
        if (!(o instanceof AccessLevel)) {
            return false;
        } else if (!super.equals(o)) {
            return false;
        } else {
            AccessLevel accessLevel = (AccessLevel)o;
            return this.getIdentAccessLevel() == accessLevel.getIdentAccessLevel();
        }
    }

    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Long.valueOf(this.getIdent()).hashCode();
        return result;
    }

    public String toString() {
        return this.accessLevelName;
    }

    public static AccessLevel getAccessLevel(AccessLevel[] accessLevels, long ident) {
        if (accessLevels == null) {
            return null;
        } else {
            AccessLevel[] var3 = accessLevels;
            int var4 = accessLevels.length;

            for(int var5 = 0; var5 < var4; ++var5) {
                AccessLevel accessLevel = var3[var5];
                if (ident == accessLevel.getIdentAccessLevel()) {
                    return accessLevel;
                }
            }

            return null;
        }
    }

    public static AccessLevel getAccessLevel(AccessLevel[] accessLevels, String name) {
        AccessLevel[] var2 = accessLevels;
        int var3 = accessLevels.length;

        for(int var4 = 0; var4 < var3; ++var4) {
            AccessLevel accessLevel = var2[var4];
            if (name.equals(accessLevel.getAccessLevelName())) {
                return accessLevel;
            }
        }

        return null;
    }

    public boolean isInitiate() {
        return this.getIdentAccessLevel() == 3L;
    }

    public boolean isView() {
        return this.getIdentAccessLevel() == 2L;
    }

    public boolean isApprove() {
        return this.getIdentAccessLevel() == 4L;
    }

    public int compareTo(@NotNull Object o) {
        AccessLevel other = (AccessLevel)o;
        if (this.getIdentAccessLevel() == other.getIdentAccessLevel()) {
            return 0;
        } else {
            return (!this.isView() || !other.isInitiate()) && (this.isApprove() || !other.isApprove()) ? 1 : -1;
        }
    }
}

