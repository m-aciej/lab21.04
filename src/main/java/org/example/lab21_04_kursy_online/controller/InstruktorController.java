package org.example.lab21_04_kursy_online.controller;

import lombok.RequiredArgsConstructor;
import org.example.lab21_04_kursy_online.model.Instruktor;
import org.example.lab21_04_kursy_online.service.InstruktorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instruktorzy")
@RequiredArgsConstructor
public class InstruktorController {

    private final InstruktorService instruktorService;

    @PostMapping
    public Instruktor dodajInstruktora(@RequestBody Instruktor instruktor){
        return instruktorService.saveInstruktor(instruktor);
    }

    @GetMapping
    public List<Instruktor> pobierzWszystkich(){
        return instruktorService.getAllInstruktorzy();
    }
}
