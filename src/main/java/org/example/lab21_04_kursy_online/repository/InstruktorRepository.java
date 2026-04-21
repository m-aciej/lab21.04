package org.example.lab21_04_kursy_online.repository;

import org.example.lab21_04_kursy_online.model.Instruktor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstruktorRepository extends JpaRepository<Instruktor, Long> {
}
