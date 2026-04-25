package com.vito.akunkeuangan.jpa.akunkeuangan;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.vito.akunkeuangan.jpa.system.LifecycleEntityPO;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessProperty;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;

@BusinessEntity("AkunKeuangan")
@Entity(
        name = "AkunKeuangan"
)
@Table(
        name = "AkunKeuangan"
)
@NamedQuery(
        name = "AkunKeuangan.findAll",
        query = "SELECT o FROM AkunKeuangan o WHERE o.identMaster = null AND o.revisionState.identRevisionState = 1 " +
                "ORDER BY o.activationType.id"
)
@NamedQuery(name = AkunKeuanganPO.FIND_AKUN_KEUANGAN_BY_ID, query = "select ak from AkunKeuangan ak,User u where u.id=ak"
        + ".idUser and u.email=:email and ak.id=:idAkun")
@NamedQuery(name = AkunKeuanganPO.FIND_AKUN_KEUANGAN_BY_ACCOUNTNUMBER, query = "select ak from AkunKeuangan ak,User u where u.id=ak.idUser and u.email=:email and ak.accountNumber=:accountNumber")
@NamedQuery(name = AkunKeuanganPO.FIND_AKUN_KEUANGAN_BY_ACCOUNTNUMBER_BYPASS, query = "select ak from AkunKeuangan ak where ak.accountNumber=:accountNumber")
@Access(AccessType.FIELD)
@NamedQuery(name = AkunKeuanganPO.FIND_ALL_BY_EMAIL, query = "select ak from AkunKeuangan ak,User u where u.id=ak"
        + ".idUser and u.email=:email and ak.identMaster is null")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class AkunKeuanganPO extends LifecycleEntityPO<AkunKeuanganPO> {
    public static final String FIND_AKUN_KEUANGAN_BY_ID = "akunKeuangan.findById";
    public static final String FIND_AKUN_KEUANGAN_BY_ACCOUNTNUMBER = "akunKeuangan.findByAccountNumber";
    public static final String FIND_AKUN_KEUANGAN_BY_ACCOUNTNUMBER_BYPASS = "akunKeuangan.findByAccountNumberByPass";
    public static final String FIND_ALL_BY_EMAIL = "akunKeuangan.findAllByIdEmail";
    @Id
    @GeneratedValue(
            generator = "seq_account_composite",
            strategy = GenerationType.SEQUENCE
    )
    @SequenceGenerator(
            name = "seq_account_composite",
            sequenceName = "seq_account_composite",
            allocationSize = 1
    )
    @Access(AccessType.PROPERTY)
    @Column(
            name = "ID",
            nullable = false,
            precision = 15
    )
    public long getId() {
        return this.getEntityIdent();
    }

    public void setId(long id) {
        this.setEntityIdent(id);
    }

    public AkunKeuanganPO() {

    }
    public long getIdent() {
        return this.getId();
    }
    @BusinessProperty("name")
    private String name;
    @BusinessProperty("description")
    private String description;
    @Column(name = "ID_USER")
    private Long idUser;
    @BusinessProperty("saldo")
    private BigDecimal saldo;
    @BusinessProperty("accountNumber")
    @Column(name = "ACCOUNT_NUMBER")
    private String accountNumber;

    private Timestamp createdDate;

    private Timestamp updatedDate;

    public AkunKeuanganPO(long identAkunKeuangan) {
        super(identAkunKeuangan);
    }

    public String getName() {
        return name;
    }

    @PrePersist
    private void init() {
//        setCreatedDate(DateUtil.convertToSqlTimestamp(DateUtil.getTime()));
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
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

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }

    public Timestamp getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Timestamp updatedDate) {
        this.updatedDate = updatedDate;
    }

    @Override
    public Object naturalKey() {
        return null;
    }

    @Override
    public AkunKeuanganPO cloneEntity() {
        AkunKeuanganPO clone = new AkunKeuanganPO(this.getEntityIdent());
        clone.setAccountNumber(this.getAccountNumber());
        clone.setName(this.getName());
        clone.setDescription(this.getDescription());
        clone.setIdUser(this.getIdUser());
        clone.setSaldo(this.getSaldo());
        return clone;
    }

    @Override
    public boolean isRevisionStatePending() {
        return true;
    }

    @Override
    public boolean isRevisionStateError() {
        return false;
    }

    @Override
    public boolean isRevisionStateReady() {
        return true;
    }

    @Override
    public AkunKeuanganPO cloneWithLifecycle() {
        return (AkunKeuanganPO)super.cloneWithLifecycle(this::cloneEntity);
    }
}
