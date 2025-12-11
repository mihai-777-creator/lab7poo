package com.example.demo.service.impl;

import com.example.demo.entity.Imbracaminte;
import com.example.demo.repository.ImbracaminteRepository;
import com.example.demo.service.ImbracaminteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImbracaminteServiceImpl implements ImbracaminteService {

    @Autowired
    private ImbracaminteRepository imbracaminteRepository;

    @Override
    public void create(Imbracaminte imbracaminte) {
        imbracaminteRepository.create(imbracaminte);
    }

    @Override
    public List<Imbracaminte> getAll() {
        return imbracaminteRepository.getAll();
    }

    @Override
    public void update(Integer id, Imbracaminte imbracaminteNoua) {
        imbracaminteRepository.update(id, imbracaminteNoua);
    }

    @Override
    public void delete(Integer id) {
        imbracaminteRepository.delete(id);
    }
}
