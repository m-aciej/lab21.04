package org.example.lab21_04_kursy_online.repository;

import org.example.lab21_04_kursy_online.model.Uczestnik;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UczestnikRepository extends JpaRepository<Uczestnik,Long> {
    @Query("select k.uczestnicy from Kurs k where k.id = :kursId")
    Page<Uczestnik> findUczestnicyByKursId(Long kursId, Pageable pageable);
}
