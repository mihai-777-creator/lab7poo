package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Electronice {

    private Integer id;
    private Integer categorieId;
    private String marca;
    private Integer garantieLuni;

    public Electronice() {}

    public Electronice(Integer id, Integer categorieId, String marca, Integer garantieLuni) {
        this.id = id;
        this.categorieId = categorieId;
        this.marca = marca;
        this.garantieLuni = garantieLuni;
    }
}
