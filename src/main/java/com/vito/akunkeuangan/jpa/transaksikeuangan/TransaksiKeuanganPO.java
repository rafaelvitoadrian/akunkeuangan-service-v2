package com.vito.akunkeuangan.jpa.transaksikeuangan;
import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.vito.akunkeuangan.jpa.cateogry.CategoryPO;
import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessProperty;
import com.vito.akunkeuangan.util.DateUtil;
import org.apache.commons.lang3.RandomStringUtils;
@BusinessEntity("TransaksiKeuangan")
@Entity(name = "TransaksiKeuangan")
@Table(name = "transaksikeuangan")
@NamedQuery(name = TransaksiKeuanganPO.FIND_TRANSAKSI_BY_AKUN, query = "select tk from TransaksiKeuangan tk,User u,"
        + "AkunKeuangan ak where u.id=ak.idUser and tk.idAkunKeuangan=ak.id and ak.identMaster is null and ak" +
        ".id=:idAkunKeuangan and u"
        + ".email=:email order by tk.transactionDate desc ")
@NamedQuery(name = TransaksiKeuanganPO.FIND_TRANSAKSI_BY_ID, query = "select tk from TransaksiKeuangan tk,User u,"
        + "AkunKeuangan ak where u.id=ak.idUser and ak.identMaster is null and tk.idAkunKeuangan=ak.id and ak" +
        ".id=:idAkunKeuangan and u"
        + ".email=:email and tk.id=:idTr ")
@Access(AccessType.FIELD)
public class TransaksiKeuanganPO extends EntityObject {
    public static final String FIND_TRANSAKSI_BY_AKUN = "transaksiKeuangan.findByAkunKeuangan";
    public static final String FIND_TRANSAKSI_BY_ID = "transaksiKeuangan.findById";
    @Id
    @GeneratedValue(
            generator = "tk_seq",
            strategy = GenerationType.SEQUENCE
    )
    @SequenceGenerator(
            name = "tk_seq",
            sequenceName = "TRANSAKSIKEUANGAN_SEQUENCE",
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
    @BusinessProperty("name")
    private String name;
    @BusinessProperty("description")
    private String description;
    @Column(name = "ID_AKUNTRANSAKSI")
    private Long idAkunKeuangan;
    @ManyToOne(
            cascade = {CascadeType.REFRESH},
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "category_id"
    )
    private CategoryPO category;
    @BusinessProperty("jenis")
    private BigDecimal jenis;
    @BusinessProperty("nominal")
    private BigDecimal nominal;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Timestamp createdDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Timestamp updatedDate;
    @BusinessProperty("transactionDate")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Column(name = "TRANSAKSI_DATE")
    private Timestamp transactionDate;
    private String externalreference;
    private String internalreference;

    @PrePersist
    private void init() {
        setCreatedDate(DateUtil.convertToSqlTimestamp(DateUtil.getTime()));
        setInternalreference(generateInternalReference());
    }

    public Timestamp getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Timestamp transactionDate) {
        this.transactionDate = transactionDate;
    }

    public CategoryPO getCategory() {
        return category;
    }

    public String getExternalreference() {
        return externalreference;
    }

    public void setExternalreference(String externalreference) {
        this.externalreference = externalreference;
    }

    public String getInternalreference() {
        return internalreference;
    }

    public void setInternalreference(String internalreference) {
        this.internalreference = internalreference;
    }

    public void setCategory(CategoryPO category) {
        this.category = category;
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

    public Long getIdAkunKeuangan() {
        return idAkunKeuangan;
    }

    public void setIdAkunKeuangan(Long idAkunKeuangan) {
        this.idAkunKeuangan = idAkunKeuangan;
    }

    public BigDecimal getJenis() {
        return jenis;
    }

    public void setJenis(BigDecimal jenis) {
        this.jenis = jenis;
    }

    public BigDecimal getNominal() {
        return nominal;
    }

    public void setNominal(BigDecimal nominal) {
        this.nominal = nominal;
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

    public String generateInternalReference(){
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyMMddHHmmss"));
//        return "STMT" + RandomStringUtils.random(8, true, true).toUpperCase()+"_"+timestamp;
        return "STMT" + timestamp + "_" +
                UUID.randomUUID().toString().substring(0, 8).toUpperCase()+"_"+ RandomStringUtils.random(8, true, true).toUpperCase();
    }

    @Override
    public Object naturalKey() {
        return null;
    }
}
