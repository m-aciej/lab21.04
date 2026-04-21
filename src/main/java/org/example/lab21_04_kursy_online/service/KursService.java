package org.example.lab21_04_kursy_online.service;

import org.example.lab21_04_kursy_online.model.Kurs;
import org.example.lab21_04_kursy_online.model.Uczestnik;
import org.example.lab21_04_kursy_online.repository.KursRepository;
import org.example.lab21_04_kursy_online.repository.UczestnikRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class KursService {
    private final KursRepository kursRepository;
    private final UczestnikRepository uczestnikRepository;

    public KursService(KursRepository kursRepository, UczestnikRepository uczestnikRepository) {
        this.kursRepository = kursRepository;
        this.uczestnikRepository = uczestnikRepository;
    }

    public Kurs saveKurs(Kurs kurs){
        return kursRepository.save(kurs);
    }

    public Page<Kurs> getAllKursy(Pageable pageable){
        return kursRepository.findAll(pageable);
    }

    public Page<Uczestnik> getUczestnicyByKursId(Long kursId, Pageable pageable){
        return uczestnikRepository.findUczestnicyByKursId(kursId, pageable);
    }
}
