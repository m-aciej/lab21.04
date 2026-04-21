package org.example.lab21_04_kursy_online.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Kurs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tytul;
    private String opis;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "instrukor_id")
    private Instruktor instruktor;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "kurs_uczestnik",
            joinColumns = @JoinColumn(name = "kurs_id"),
            inverseJoinColumns = @JoinColumn(name = "uczestnik_id")
    )
    private List<Uczestnik> uczestnicy;
}
