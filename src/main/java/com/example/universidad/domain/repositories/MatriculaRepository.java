package com.example.universidad.domain.repositories;

import com.example.universidad.domain.entities.Matricula;

import java.util.List;
import java.util.Optional;

public interface MatriculaRepository {
    Matricula save(Matricula matricula);
    Optional<Matricula> findById(Long id);
    List<Matricula> findAll();
    void deleteById(Long id);
    List<Matricula> findByEstudianteId(Long estudianteId);
    List<Matricula> findByCursoId(Long cursoId);
    Optional<Matricula> findByEstudianteIdAndCursoId(Long estudianteId, Long cursoId);
    List<Matricula> findByEstado(String estado);
}
