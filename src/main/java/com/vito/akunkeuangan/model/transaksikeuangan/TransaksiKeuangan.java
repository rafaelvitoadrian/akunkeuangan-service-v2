package com.vito.akunkeuangan.model.transaksikeuangan;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.vito.akunkeuangan.model.Base;
import com.vito.akunkeuangan.model.category.Category;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Getter
@Setter
public class TransaksiKeuangan extends Base {
    private String name;
    private String description;
    private Long idAkunKeuangan;
    private Category category;
    private BigDecimal jenis;
    private BigDecimal nominal;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Timestamp transactionDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Timestamp createdDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Timestamp updatedDate;
    private String externalreference;
    private String internalreference;

    public TransaksiKeuangan() {
    }

    public TransaksiKeuangan(long ident) {
        super(ident);
    }

    @Override
    public void setIdent(long ident) {
        super.setIdent(ident);
    }

    public long getId() {
        return getIdent();
    }

    public void setId(long id) {
        setIdent(id);
    }
}
