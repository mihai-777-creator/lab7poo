package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class ProduseAlimentare {

    private Integer id;
    private Integer categorieId;
    private LocalDate dataExpirare;
    private Boolean esteBio;

    public ProduseAlimentare() {}

    public ProduseAlimentare(Integer id, Integer categorieId, LocalDate dataExpirare, Boolean esteBio) {
        this.id = id;
        this.categorieId = categorieId;
        this.dataExpirare = dataExpirare;
        this.esteBio = esteBio;
    }
}
