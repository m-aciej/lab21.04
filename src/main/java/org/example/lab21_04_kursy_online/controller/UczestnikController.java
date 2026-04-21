package org.example.lab21_04_kursy_online.controller;

import lombok.RequiredArgsConstructor;
import org.example.lab21_04_kursy_online.model.Uczestnik;
import org.example.lab21_04_kursy_online.service.KursService;
import org.example.lab21_04_kursy_online.service.ZapisyService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/uczestnicy")
@RequiredArgsConstructor
public class UczestnikController {

    private final ZapisyService zapisyService;
    private final KursService kursService;

    @PostMapping
    public Uczestnik dodajUczestnika(@RequestBody Uczestnik uczestnik){
        return zapisyService.saveUczestnik(uczestnik);
    }

    @GetMapping("/kurs/{kursId}")
    public Page<Uczestnik> pobierzZapisyNaKurs(
            @PathVariable Long kursId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
                return kursService.getUczestnicyByKursId(kursId, PageRequest.of(page, size));
    }
}
