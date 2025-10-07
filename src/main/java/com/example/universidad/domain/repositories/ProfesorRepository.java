package com.example.universidad.domain.repositories;

import com.example.universidad.domain.entities.Profesor;

import java.util.List;
import java.util.Optional;

public interface ProfesorRepository {
    Profesor save(Profesor profesor);
    Optional<Profesor> findById(Long id);
    List<Profesor> findAll();
    void deleteById(Long id);
    Optional<Profesor> findByEmail(String email);
    List<Profesor> findByAreaId(Long areaId);
}
