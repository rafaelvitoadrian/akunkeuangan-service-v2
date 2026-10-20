package com.vito.akunkeuangan.jpa.security;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.vito.akunkeuangan.jpa.JpaEntity;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessIdentifier;
import com.vito.akunkeuangan.model.business.BusinessProperty;
import com.vito.akunkeuangan.model.security.IFunction;
import com.vito.akunkeuangan.util.NaturalKeyBuilder;
import lombok.Generated;

@BusinessEntity("Function")
@Entity(
        name = "Function"
)
@NamedQueries({@NamedQuery(
        name = "Function.fetchAllFunctions",
        query = "FROM Function"
), @NamedQuery(
        name = "Function.fetchByName",
        query = "select f from Function f where f.functionName = :name"
)})
@Table(
        name = "FUNCTION",
        uniqueConstraints = {}
)
public class FunctionPO extends JpaEntity implements IFunction {
    public static final String NAMED_QUERY_FETCH_BY_NAME = "Function.fetchByName";
    @BusinessProperty("Name")
    @BusinessIdentifier
    private String functionName;
    @BusinessProperty
    private AuthLevelPO authLevel;
    @BusinessProperty
    private String description;

    public FunctionPO(long id) {
        super(id);
    }

    private FunctionPO(long ident, String functionName, AuthLevelPO authLevel, String category, String description) {
        super(ident);
        this.functionName = functionName;
        this.authLevel = authLevel;
        this.description = description;
    }

    public Object naturalKey() {
        return NaturalKeyBuilder.aNaturalKey().withObject(this.functionName).build();
    }

    @Id
    @Column(
            name = "IDENT_FUNCTION",
            nullable = false,
            insertable = true,
            updatable = true,
            precision = 15,
            scale = 0
    )
    public long getIdentFunction() {
        return this.getEntityIdent();
    }

    public void setIdentFunction(long identFunction) {
        this.setEntityIdent(identFunction);
    }

    @Column(
            name = "FUNCTIONNAME",
            unique = false,
            nullable = false,
            insertable = true,
            updatable = true,
            length = 64
    )
    public String getFunctionName() {
        return this.functionName;
    }

    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "IDENT_AUTHLEVEL",
            unique = false,
            nullable = false,
            insertable = true,
            updatable = true
    )
    public AuthLevelPO getAuthLevel() {
        return this.authLevel;
    }

    @Column(
            name = "DESCRIPTION",
            unique = false,
            nullable = true,
            insertable = true,
            updatable = true,
            length = 500
    )
    public String getDescription() {
        return this.description;
    }

    @Generated
    public static FunctionPOBuilder builder() {
        return new FunctionPOBuilder();
    }

    @Generated
    public void setFunctionName(String functionName) {
        this.functionName = functionName;
    }

    @Generated
    public void setAuthLevel(AuthLevelPO authLevel) {
        this.authLevel = authLevel;
    }

    @Generated
    public void setDescription(String description) {
        this.description = description;
    }

    @Generated
    public FunctionPO() {
    }

    @Generated
    public static class FunctionPOBuilder {
        @Generated
        private long ident;
        @Generated
        private String functionName;
        @Generated
        private AuthLevelPO authLevel;
        @Generated
        private String category;
        @Generated
        private String description;

        @Generated
        FunctionPOBuilder() {
        }

        @Generated
        public FunctionPOBuilder ident(long ident) {
            this.ident = ident;
            return this;
        }

        @Generated
        public FunctionPOBuilder functionName(String functionName) {
            this.functionName = functionName;
            return this;
        }

        @Generated
        public FunctionPOBuilder authLevel(AuthLevelPO authLevel) {
            this.authLevel = authLevel;
            return this;
        }

        @Generated
        public FunctionPOBuilder category(String category) {
            this.category = category;
            return this;
        }

        @Generated
        public FunctionPOBuilder description(String description) {
            this.description = description;
            return this;
        }

        @Generated
        public FunctionPO build() {
            return new FunctionPO(this.ident, this.functionName, this.authLevel, this.category, this.description);
        }

        @Generated
        public String toString() {
            return "FunctionPO.FunctionPOBuilder(ident=" + this.ident + ", functionName=" + this.functionName + ", authLevel=" + this.authLevel + ", category=" + this.category + ", description=" + this.description + ")";
        }
    }
}

