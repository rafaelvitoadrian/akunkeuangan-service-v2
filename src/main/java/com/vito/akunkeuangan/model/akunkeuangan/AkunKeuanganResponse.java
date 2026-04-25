package com.vito.akunkeuangan.model.akunkeuangan;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Timestamp;
@Setter
@Getter
public class AkunKeuanganResponse {
    private Long id;
    private String name;
    private String description;
    private Long idUser;
    private BigDecimal saldo;

    private Timestamp createdDate;

    private Timestamp updatedDate;

}
