package com.example.demo.service;

import com.example.demo.entity.Imbracaminte;

import java.util.List;

public interface ImbracaminteService {

    void create(Imbracaminte imbracaminte);

    List<Imbracaminte> getAll();

    void update(Integer id, Imbracaminte imbracaminteNoua);

    void delete(Integer id);
}
