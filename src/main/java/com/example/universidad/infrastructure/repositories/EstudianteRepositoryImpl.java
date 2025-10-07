package com.example.universidad.infrastructure.repositories;

import com.example.universidad.application.mappers.EstudianteMapper;
import com.example.universidad.domain.entities.Estudiante;
import com.example.universidad.domain.repositories.EstudianteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class EstudianteRepositoryImpl implements EstudianteRepository {
    
    private final JpaEstudianteRepository jpaEstudianteRepository;
    private final EstudianteMapper estudianteMapper;
    
    @Override
    public Estudiante save(Estudiante estudiante) {
        var estudianteEntity = estudianteMapper.toEntity(estudiante);
        var savedEntity = jpaEstudianteRepository.save(estudianteEntity);
        return estudianteMapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Estudiante> findById(Long id) {
        return jpaEstudianteRepository.findById(id)
                .map(estudianteMapper::toDomain);
    }
    
    @Override
    public List<Estudiante> findAll() {
        var entities = jpaEstudianteRepository.findAll();
        return estudianteMapper.toDomainList(entities);
    }
    
    @Override
    public void deleteById(Long id) {
        jpaEstudianteRepository.deleteById(id);
    }
    
    @Override
    public Optional<Estudiante> findByEmail(String email) {
        return jpaEstudianteRepository.findByEmail(email)
                .map(estudianteMapper::toDomain);
    }
    
    @Override
    public Optional<Estudiante> findByNumeroEstudiante(String numeroEstudiante) {
        return jpaEstudianteRepository.findByNumeroEstudiante(numeroEstudiante)
                .map(estudianteMapper::toDomain);
    }
    
    @Override
    public List<Estudiante> findByCarreraId(Long carreraId) {
        var entities = jpaEstudianteRepository.findByCarreraId(carreraId);
        return estudianteMapper.toDomainList(entities);
    }
}
