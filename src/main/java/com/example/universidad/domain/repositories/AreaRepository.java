package com.example.universidad.domain.repositories;

import com.example.universidad.domain.entities.Area;

import java.util.List;
import java.util.Optional;

public interface AreaRepository {
    Area save(Area area);
    Optional<Area> findById(Long id);
    List<Area> findAll();
    void deleteById(Long id);
    Optional<Area> findByNombre(String nombre);
}
