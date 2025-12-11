package com.example.demo.service;

import com.example.demo.entity.Jucarii;
import java.util.List;

public interface JucariiService {

    void create(Jucarii jucarie);

    List<Jucarii> getAll();

    void update(Integer id, Jucarii jucarieNoua);

    void delete(Integer id);
}
