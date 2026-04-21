package org.example.lab21_04_kursy_online.service;

import org.example.lab21_04_kursy_online.model.Uczestnik;
import org.example.lab21_04_kursy_online.repository.UczestnikRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZapisyService {

    @Autowired
    private UczestnikRepository uczestnikRepository;

    public Uczestnik saveUczestnik(Uczestnik uczestnik){
        return uczestnikRepository.save(uczestnik);
    }

    public List<Uczestnik> getAllUczestnicy(){
        return uczestnikRepository.findAll();
    }
}
