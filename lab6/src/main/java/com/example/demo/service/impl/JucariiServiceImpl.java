package com.example.demo.service.impl;

import com.example.demo.entity.Jucarii;
import com.example.demo.repository.JucariiRepository;
import com.example.demo.service.JucariiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JucariiServiceImpl implements JucariiService {

    @Autowired
    private JucariiRepository jucariiRepository;

    @Override
    public void create(Jucarii jucarie) {
        jucariiRepository.create(jucarie);
    }

    @Override
    public List<Jucarii> getAll() {
        return jucariiRepository.getAll();
    }

    @Override
    public void update(Integer id, Jucarii jucarieNoua) {
        jucariiRepository.update(id, jucarieNoua);
    }

    @Override
    public void delete(Integer id) {
        jucariiRepository.delete(id);
    }
}
