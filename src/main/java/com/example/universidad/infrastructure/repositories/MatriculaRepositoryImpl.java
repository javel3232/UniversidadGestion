package com.example.universidad.infrastructure.repositories;

import com.example.universidad.application.mappers.MatriculaMapper;
import com.example.universidad.domain.entities.Matricula;
import com.example.universidad.domain.repositories.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MatriculaRepositoryImpl implements MatriculaRepository {
    
    private final JpaMatriculaRepository jpaMatriculaRepository;
    private final MatriculaMapper matriculaMapper;
    
    @Override
    public Matricula save(Matricula matricula) {
        var matriculaEntity = matriculaMapper.toEntity(matricula);
        var savedEntity = jpaMatriculaRepository.save(matriculaEntity);
        return matriculaMapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Matricula> findById(Long id) {
        return jpaMatriculaRepository.findById(id)
                .map(matriculaMapper::toDomain);
    }
    
    @Override
    public List<Matricula> findAll() {
        var entities = jpaMatriculaRepository.findAll();
        return matriculaMapper.toDomainList(entities);
    }
    
    @Override
    public void deleteById(Long id) {
        jpaMatriculaRepository.deleteById(id);
    }
    
    @Override
    public List<Matricula> findByEstudianteId(Long estudianteId) {
        var entities = jpaMatriculaRepository.findByEstudianteId(estudianteId);
        return matriculaMapper.toDomainList(entities);
    }
    
    @Override
    public List<Matricula> findByCursoId(Long cursoId) {
        var entities = jpaMatriculaRepository.findByCursoId(cursoId);
        return matriculaMapper.toDomainList(entities);
    }
    
    @Override
    public Optional<Matricula> findByEstudianteIdAndCursoId(Long estudianteId, Long cursoId) {
        return jpaMatriculaRepository.findByEstudianteIdAndCursoId(estudianteId, cursoId)
                .map(matriculaMapper::toDomain);
    }
    
    @Override
    public List<Matricula> findByEstado(String estado) {
        var entities = jpaMatriculaRepository.findByEstado(estado);
        return matriculaMapper.toDomainList(entities);
    }
}
