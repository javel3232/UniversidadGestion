package com.example.universidad.domain.repositories;

import com.example.universidad.domain.entities.Curso;

import java.util.List;
import java.util.Optional;

public interface CursoRepository {
    Curso save(Curso curso);
    Optional<Curso> findById(Long id);
    List<Curso> findAll();
    void deleteById(Long id);
    Optional<Curso> findByCodigo(String codigo);
    List<Curso> findByCarreraId(Long carreraId);
    List<Curso> findByProfesorId(Long profesorId);
}
