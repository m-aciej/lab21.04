package org.example.lab21_04_kursy_online.controller;

import lombok.RequiredArgsConstructor;
import org.example.lab21_04_kursy_online.model.Kurs;
import org.example.lab21_04_kursy_online.service.KursService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kursy")
@RequiredArgsConstructor
public class KursController {

    private final KursService kursService;

    @PostMapping
    public Kurs dodajKurs(@RequestBody Kurs kurs){
        return kursService.saveKurs(kurs);
    }

    @GetMapping
    public Page<Kurs> pobierzKursy(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return kursService.getAllKursy(PageRequest.of(page, size));
    }
}
