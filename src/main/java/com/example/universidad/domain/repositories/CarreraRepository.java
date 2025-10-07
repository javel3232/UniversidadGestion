package com.example.universidad.domain.repositories;

import com.example.universidad.domain.entities.Carrera;

import java.util.List;
import java.util.Optional;

public interface CarreraRepository {
    Carrera save(Carrera carrera);
    Optional<Carrera> findById(Long id);
    List<Carrera> findAll();
    void deleteById(Long id);
    Optional<Carrera> findByNombre(String nombre);
}
