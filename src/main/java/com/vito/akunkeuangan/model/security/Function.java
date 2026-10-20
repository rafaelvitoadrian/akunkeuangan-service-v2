package com.vito.akunkeuangan.model.security;

import com.vito.akunkeuangan.model.Base;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessIdentifier;
import lombok.Generated;

@BusinessEntity("Function")
public class Function extends Base implements IFunction {
    @BusinessIdentifier("Name")
    private String functionName;
    private AuthLevel authLevel;
    private String category;
    private String description;

    public Function(long ident, String functionName, AuthLevel authLevel, String description) {
        super(ident);
        this.setFunctionName(functionName);
        this.setAuthLevel(authLevel);
//        this.setCategory(category);
        this.setDescription(description);
    }

    public long getIdentFunction() {
        return this.getIdent();
    }

    public void setIdentFunction(long identFunction) {
        this.setIdent(identFunction);
    }

    @Generated
    public static FunctionBuilder builder() {
        return new FunctionBuilder();
    }

    @Generated
    public Function() {
    }

    @Generated
    public String getFunctionName() {
        return this.functionName;
    }

    @Generated
    public AuthLevel getAuthLevel() {
        return this.authLevel;
    }

    @Generated
    public String getCategory() {
        return this.category;
    }

    @Generated
    public String getDescription() {
        return this.description;
    }

    @Generated
    public void setFunctionName(String functionName) {
        this.functionName = functionName;
    }

    @Generated
    public void setAuthLevel(AuthLevel authLevel) {
        this.authLevel = authLevel;
    }

    @Generated
    public void setCategory(String category) {
        this.category = category;
    }

    @Generated
    public void setDescription(String description) {
        this.description = description;
    }

    @Generated
    public static class FunctionBuilder {
        @Generated
        private long ident;
        @Generated
        private String functionName;
        @Generated
        private AuthLevel authLevel;
        @Generated
        private String category;
        @Generated
        private String description;

        @Generated
        FunctionBuilder() {
        }

        @Generated
        public FunctionBuilder ident(long ident) {
            this.ident = ident;
            return this;
        }

        @Generated
        public FunctionBuilder functionName(String functionName) {
            this.functionName = functionName;
            return this;
        }

        @Generated
        public FunctionBuilder authLevel(AuthLevel authLevel) {
            this.authLevel = authLevel;
            return this;
        }

        @Generated
        public FunctionBuilder category(String category) {
            this.category = category;
            return this;
        }

        @Generated
        public FunctionBuilder description(String description) {
            this.description = description;
            return this;
        }

        @Generated
        public Function build() {
            return new Function(this.ident, this.functionName, this.authLevel, this.description);
        }

        @Generated
        public String toString() {
            return "Function.FunctionBuilder(ident=" + this.ident + ", functionName=" + this.functionName + ", authLevel=" + this.authLevel + ", category=" + this.category + ", description=" + this.description + ")";
        }
    }
}

