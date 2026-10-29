package com.vito.akunkeuangan.model.category;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.vito.akunkeuangan.model.Base;
import com.vito.akunkeuangan.model.akunkeuangan.AkunKeuangan;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Getter
@Setter
public class Category extends Base {
    private String category_name;
    private BigDecimal category_type;
    private AkunKeuangan akunKeuangan;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Timestamp createdDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Timestamp updatedDate;

    public Category() {
    }

    public Category(long ident) {
        super(ident);
    }

    @Override
    public void setIdent(long ident) {
        super.setIdent(ident);
    }

    // Preserve the existing API's id property and map PO.getId() through BeanAssembler.
    public long getId() {
        return getIdent();
    }

    public void setId(long id) {
        setIdent(id);
    }
}
