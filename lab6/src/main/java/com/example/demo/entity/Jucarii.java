package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Jucarii {

    private Integer id;
    private Integer categorieId;
    private Integer varstaMinima;
    private String tip;

    public Jucarii() {}

    public Jucarii(Integer id, Integer categorieId, Integer varstaMinima, String tip) {
        this.id = id;
        this.categorieId = categorieId;
        this.varstaMinima = varstaMinima;
        this.tip = tip;
    }
}
