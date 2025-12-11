package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Categorie {

    private Integer id;
    private String nume;
    private String descriere;

    public Categorie() {}

    public Categorie(Integer id, String nume, String descriere) {
        this.id = id;
        this.nume = nume;
        this.descriere = descriere;
    }
}
