package org.example.lab21_04_kursy_online.service;

import org.example.lab21_04_kursy_online.model.Instruktor;
import org.example.lab21_04_kursy_online.repository.InstruktorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstruktorService {

    private InstruktorRepository instruktorRepository;

    @Autowired
    public void setInstruktorRepository(InstruktorRepository instruktorRepository) {
        this.instruktorRepository = instruktorRepository;
    }

    public Instruktor saveInstruktor(Instruktor instruktor){
        return instruktorRepository.save(instruktor);
    }

    public List<Instruktor> getAllInstruktorzy(){
        return instruktorRepository.findAll();
    }
}
