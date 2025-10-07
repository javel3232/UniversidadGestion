package com.example.universidad.application.services;

import com.example.universidad.application.dtos.MatriculaDto;
import com.example.universidad.application.mappers.MatriculaMapper;
import com.example.universidad.domain.entities.Matricula;
import com.example.universidad.domain.repositories.CursoRepository;
import com.example.universidad.domain.repositories.EstudianteRepository;
import com.example.universidad.domain.repositories.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MatriculaService {
    
    private final MatriculaRepository matriculaRepository;
    private final EstudianteRepository estudianteRepository;
    private final CursoRepository cursoRepository;
    private final MatriculaMapper matriculaMapper;
    
    public MatriculaDto crearMatricula(MatriculaDto matriculaDto) {
        
        var estudiante = estudianteRepository.findById(matriculaDto.getEstudianteId())
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
        
        
        var curso = cursoRepository.findById(matriculaDto.getCursoId())
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        
        
        if (!curso.getCarrera().getId().equals(estudiante.getCarrera().getId())) {
            throw new RuntimeException("El curso no pertenece a la carrera del estudiante");
        }
        
        
        if (matriculaRepository.findByEstudianteIdAndCursoId(
                matriculaDto.getEstudianteId(), matriculaDto.getCursoId()).isPresent()) {
            throw new RuntimeException("El estudiante ya está matriculado en este curso");
        }
        
        
        var matricula = Matricula.builder()
                .estudiante(estudiante)
                .curso(curso)
                .fechaMatricula(matriculaDto.getFechaMatricula() != null ? 
                    matriculaDto.getFechaMatricula() : LocalDate.now())
                .estado(matriculaDto.getEstado() != null ? 
                    matriculaDto.getEstado() : "ACTIVA")
                .calificacion(matriculaDto.getCalificacion())
                .observaciones(matriculaDto.getObservaciones())
                .build();
        
        var savedMatricula = matriculaRepository.save(matricula);
        return matriculaMapper.toDto(savedMatricula);
    }
    
    @Transactional(readOnly = true)
    public List<MatriculaDto> getMatriculasPorEstudiante(Long estudianteId) {
        var matriculas = matriculaRepository.findByEstudianteId(estudianteId);
        return matriculaMapper.toDtoList(matriculas);
    }
    
    @Transactional(readOnly = true)
    public List<MatriculaDto> getMatriculasPorCurso(Long cursoId) {
        var matriculas = matriculaRepository.findByCursoId(cursoId);
        return matriculaMapper.toDtoList(matriculas);
    }
    
    public MatriculaDto actualizarCalificacion(Long matriculaId, Double calificacion) {
        var matricula = matriculaRepository.findById(matriculaId)
                .orElseThrow(() -> new RuntimeException("Matrícula no encontrada"));
        
        matricula.setCalificacion(calificacion);
        if (calificacion != null && calificacion >= 3.0) {
            matricula.setEstado("COMPLETADA");
        }
        
        var updatedMatricula = matriculaRepository.save(matricula);
        return matriculaMapper.toDto(updatedMatricula);
    }
    
    public void retirarMatricula(Long matriculaId) {
        var matricula = matriculaRepository.findById(matriculaId)
                .orElseThrow(() -> new RuntimeException("Matrícula no encontrada"));
        
        matricula.setEstado("RETIRADA");
        matriculaRepository.save(matricula);
    }
    
    @Transactional(readOnly = true)
    public MatriculaDto getMatriculaById(Long id) {
        var matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matrícula no encontrada con ID: " + id));
        return matriculaMapper.toDto(matricula);
    }
    
    @Transactional(readOnly = true)
    public List<MatriculaDto> getAllMatriculas() {
        var matriculas = matriculaRepository.findAll();
        return matriculaMapper.toDtoList(matriculas);
    }
}
