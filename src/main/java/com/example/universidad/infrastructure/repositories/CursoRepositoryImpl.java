package com.example.universidad.infrastructure.repositories;

import com.example.universidad.application.mappers.CursoMapper;
import com.example.universidad.domain.entities.Curso;
import com.example.universidad.domain.repositories.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CursoRepositoryImpl implements CursoRepository {
    
    private final JpaCursoRepository jpaCursoRepository;
    private final CursoMapper cursoMapper;
    
    @Override
    public Curso save(Curso curso) {
        var cursoEntity = cursoMapper.toEntity(curso);
        var savedEntity = jpaCursoRepository.save(cursoEntity);
        return cursoMapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Curso> findById(Long id) {
        return jpaCursoRepository.findById(id)
                .map(cursoMapper::toDomain);
    }
    
    @Override
    public List<Curso> findAll() {
        var entities = jpaCursoRepository.findAll();
        return cursoMapper.toDomainList(entities);
    }
    
    @Override
    public void deleteById(Long id) {
        jpaCursoRepository.deleteById(id);
    }
    
    @Override
    public Optional<Curso> findByCodigo(String codigo) {
        return jpaCursoRepository.findByCodigo(codigo)
                .map(cursoMapper::toDomain);
    }
    
    @Override
    public List<Curso> findByCarreraId(Long carreraId) {
        var entities = jpaCursoRepository.findByCarreraId(carreraId);
        return cursoMapper.toDomainList(entities);
    }
    
    @Override
    public List<Curso> findByProfesorId(Long profesorId) {
        var entities = jpaCursoRepository.findByProfesorId(profesorId);
        return cursoMapper.toDomainList(entities);
    }
}
