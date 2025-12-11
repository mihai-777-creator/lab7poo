package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Imbracaminte {

    private Integer id;
    private Integer categorieId;
    private String marime;
    private String material;
    private String pret;

    public Imbracaminte() {}

    public Imbracaminte(Integer id, Integer categorieId, String marime, String material, String pret) {
        this.id = id;
        this.categorieId = categorieId;
        this.marime = marime;
        this.material = material;
        this.pret = pret;
    }
}
