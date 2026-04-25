package com.vito.akunkeuangan.jpa.cateogry;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessProperty;
import com.vito.akunkeuangan.util.DateUtil;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
@BusinessEntity("Category")
@Entity(name = "Category")
@Table(name = "category")
@NamedQuery(name = CategoryPO.FIND_CATEGORY_BY_AKUN, query = "select c from Category c,User u,"
        + "AkunKeuangan ak where u.id=ak.idUser and c.akunKeuangan.id=ak.id and ak.id=:idAkunKeuangan and u"
        + ".email=:email order by c.createdDate desc ")
@NamedQuery(name = CategoryPO.FIND_CATEGORY_BY_ID, query = "select c from Category c,User u,"
        + "AkunKeuangan ak where u.id=ak.idUser and c.akunKeuangan.id=ak.id and ak.id=:idAkunKeuangan and u"
        + ".email=:email and c.id=:idC ")
@NamedQuery(name = CategoryPO.FIND_CATEGORY_BY_AKUN_BYPASS, query = "select c from Category c,"
        + "AkunKeuangan ak where c.akunKeuangan.id=ak.id and ak.id=:idAkunKeuangan")
@Access(AccessType.FIELD)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class CategoryPO extends EntityObject {
    public static final String FIND_CATEGORY_BY_AKUN = "category.findByAkunKeuangan";
    public static final String FIND_CATEGORY_BY_AKUN_BYPASS = "category.findByAkunKeuanganBypass";
    public static final String FIND_CATEGORY_BY_ID = "category.findById";
    @Id
    @GeneratedValue(
            generator = "c_seq",
            strategy = GenerationType.SEQUENCE
    )
    @SequenceGenerator(
            name = "c_seq",
            sequenceName = "CATEGORY_SEQUENCE",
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
    @Column(name = "category_name")
    @BusinessProperty("category_name")
    private String category_name;
    @BusinessProperty("category_type")
    @Column(name = "category_type")
    private BigDecimal category_type;

    @ManyToOne(
            cascade = {CascadeType.REFRESH},
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "ID_AKUNTRANSAKSI"
    )
    private AkunKeuanganPO akunKeuangan;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Timestamp createdDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Timestamp updatedDate;

    public CategoryPO(Long identCategory){
        super(identCategory);
    }

    public CategoryPO() {

    }

    @PrePersist
    private void init() {
        setCreatedDate(DateUtil.convertToSqlTimestamp(DateUtil.getTime()));
    }

    public String getCategory_name() {
        return category_name;
    }

    public void setCategory_name(String category_name) {
        this.category_name = category_name;
    }

    public BigDecimal getCategory_type() {
        return category_type;
    }

    public void setCategory_type(BigDecimal category_type) {
        this.category_type = category_type;
    }

    public AkunKeuanganPO getAkunKeuangan() {
        return akunKeuangan;
    }

    public void setAkunKeuangan(AkunKeuanganPO akunKeuangan) {
        this.akunKeuangan = akunKeuangan;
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
}
