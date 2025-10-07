package com.example.universidad.domain.repositories;

import com.example.universidad.domain.entities.Estudiante;

import java.util.List;
import java.util.Optional;

public interface EstudianteRepository {
    Estudiante save(Estudiante estudiante);
    Optional<Estudiante> findById(Long id);
    List<Estudiante> findAll();
    void deleteById(Long id);
    Optional<Estudiante> findByEmail(String email);
    Optional<Estudiante> findByNumeroEstudiante(String numeroEstudiante);
    List<Estudiante> findByCarreraId(Long carreraId);
}
