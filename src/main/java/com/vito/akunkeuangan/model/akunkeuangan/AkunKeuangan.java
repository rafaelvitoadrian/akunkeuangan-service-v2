package com.vito.akunkeuangan.model.akunkeuangan;

import com.fasterxml.jackson.annotation.JsonAlias;

import com.vito.akunkeuangan.model.Base;
import com.vito.akunkeuangan.model.system.IGetLifecycleEntity;
import com.vito.akunkeuangan.model.system.LifecycleEntity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

public class AkunKeuangan extends Base implements Comparable, IGetLifecycleEntity {
    private String name;
    private String description;
    private Long idUser;
    private BigDecimal saldo;
    private String accountNumber;
    private Long accountType;
    private LifecycleEntity lifecycleEntity = new LifecycleEntity();
    @Override
    public LifecycleEntity getLifecycleEntity() {
        return this.lifecycleEntity;
    }
    public AkunKeuangan(long ident) {
        super(ident);
    }

    @Override
    @JsonAlias("id")
    public void setIdent(long ident) {
        super.setIdent(ident);
    }
    @Override
    public int compareTo(Object o) {
        return 0;
    }
    public AkunKeuangan() {

    }
    public Long getAccountType() {
        return accountType;
    }

    public void setAccountType(Long accountType) {
        this.accountType = accountType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getIdUser() {
        return idUser;
    }

    public void setIdUser(Long idUser) {
        this.idUser = idUser;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setLifecycleEntity(LifecycleEntity lifecycleEntity) {
        this.lifecycleEntity = lifecycleEntity;
    }
}
