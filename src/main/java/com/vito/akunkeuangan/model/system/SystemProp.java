package com.vito.akunkeuangan.model.system;

import com.vito.akunkeuangan.model.Base;
import com.vito.akunkeuangan.model.business.BusinessIdentifier;
import java.util.List;

public class SystemProp extends Base {
    private static final List<String> VALID_TRUE_REPRESENTATIONS = List.of("1", "yes", "true");
    private String propName;
    private String propValue;
    private boolean readOnly;

    public SystemProp() {
    }

    public SystemProp(String name, String value) {
        this.propName = name;
        this.propValue = value;
    }

    public void setIdentSystemProp(long ident) {
        this.setIdent(ident);
    }

    public long getIdentSystemProp() {
        return this.getIdent();
    }

    @BusinessIdentifier("PropName")
    public String getPropName() {
        return this.propName;
    }

    public void setPropName(String propName) {
        this.propName = propName;
    }


    @BusinessIdentifier("PropValue")
    public String getPropValue() {
        return this.propValue;
    }

    public void setPropValue(String propValue) {
        this.propValue = propValue;
    }

    @BusinessIdentifier
    public boolean isReadOnly() {
        return this.readOnly;
    }

    public void setReadOnly(boolean readOnly) {
        this.readOnly = readOnly;
    }

    public static boolean isTrue(ISystemProp property) {
        if (property != null && property.getPropValue() != null) {
            String propValueLowerCase = property.getPropValue().toLowerCase();
            return VALID_TRUE_REPRESENTATIONS.contains(propValueLowerCase);
        } else {
            return false;
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("ident=");
        builder.append(this.getIdent());
        builder.append(";name=");
        builder.append(this.propName);
        builder.append(";value=");
        builder.append(this.propValue);
        return builder.toString();
    }
}
