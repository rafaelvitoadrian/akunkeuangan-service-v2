package com.vito.akunkeuangan.audit.model;


import java.io.Serializable;
import lombok.Generated;

public class User implements Serializable {

    private String name;
    private String actingAs;

    @Generated
    User() {
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String getActingAs() {
        return this.actingAs;
    }

    @Generated
    public void setName(String name) {
        this.name = name;
    }

    @Generated
    public void setActingAs(String actingAs) {
        this.actingAs = actingAs;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof User)) {
            return false;
        } else {
            User other = (User) o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$name = this.getName();
                Object other$name = other.getName();
                if (this$name == null) {
                    if (other$name != null) {
                        return false;
                    }
                } else if (!this$name.equals(other$name)) {
                    return false;
                }

                Object this$actingAs = this.getActingAs();
                Object other$actingAs = other.getActingAs();
                if (this$actingAs == null) {
                    if (other$actingAs != null) {
                        return false;
                    }
                } else if (!this$actingAs.equals(other$actingAs)) {
                    return false;
                }

                return true;
            }
        }
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof User;
    }

    @Generated
    public int hashCode() {
        boolean PRIME = true;
        int result = 1;
        Object $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        Object $actingAs = this.getActingAs();
        result = result * 59 + ($actingAs == null ? 43 : $actingAs.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        String var10000 = this.getName();
        return "User(name=" + var10000 + ", actingAs=" + this.getActingAs() + ")";
    }
}
