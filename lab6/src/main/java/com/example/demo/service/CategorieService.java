package com.example.demo.service;

import com.example.demo.entity.Categorie;

import java.util.List;

public interface CategorieService {

    void create(Categorie categorie);

    List<Categorie> getAll();

    void update(Integer id, Categorie categorieNoua);

    void delete(Integer id);
}
