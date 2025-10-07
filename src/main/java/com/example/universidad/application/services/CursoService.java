package com.example.universidad.application.services;

import com.example.universidad.application.dtos.CursoDto;
import com.example.universidad.application.mappers.CursoMapper;
import com.example.universidad.domain.repositories.CarreraRepository;
import com.example.universidad.domain.repositories.CursoRepository;
import com.example.universidad.domain.repositories.ProfesorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CursoService {
    
    private final CursoRepository cursoRepository;
    private final ProfesorRepository profesorRepository;
    private final CarreraRepository carreraRepository;
    private final CursoMapper cursoMapper;
    
    public CursoDto createCurso(CursoDto cursoDto) {
        if (cursoRepository.findByCodigo(cursoDto.getCodigo()).isPresent()) {
            throw new RuntimeException("Ya existe un curso con el código: " + cursoDto.getCodigo());
        }
        
        var profesor = profesorRepository.findById(cursoDto.getProfesorId())
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + cursoDto.getProfesorId()));
        
        var carrera = carreraRepository.findById(cursoDto.getCarreraId())
                .orElseThrow(() -> new RuntimeException("Carrera no encontrada con ID: " + cursoDto.getCarreraId()));
        
        var curso = cursoMapper.toDomain(cursoDto);
        curso.setProfesor(profesor);
        curso.setCarrera(carrera);
        
        var savedCurso = cursoRepository.save(curso);
        return cursoMapper.toDto(savedCurso);
    }
    
    @Transactional(readOnly = true)
    public CursoDto getCursoById(Long id) {
        var curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + id));
        return cursoMapper.toDto(curso);
    }
    
    @Transactional(readOnly = true)
    public List<CursoDto> getAllCursos() {
        var cursos = cursoRepository.findAll();
        return cursoMapper.toDtoList(cursos);
    }
    
    @Transactional(readOnly = true)
    public List<CursoDto> getCursosByCarrera(Long carreraId) {
        var cursos = cursoRepository.findByCarreraId(carreraId);
        return cursoMapper.toDtoList(cursos);
    }
    
    @Transactional(readOnly = true)
    public List<CursoDto> getCursosByProfesor(Long profesorId) {
        var cursos = cursoRepository.findByProfesorId(profesorId);
        return cursoMapper.toDtoList(cursos);
    }
    
    public CursoDto updateCurso(Long id, CursoDto cursoDto) {
        var existingCurso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + id));
        
        var cursoWithSameCode = cursoRepository.findByCodigo(cursoDto.getCodigo());
        if (cursoWithSameCode.isPresent() && !cursoWithSameCode.get().getId().equals(id)) {
            throw new RuntimeException("Ya existe un curso con el código: " + cursoDto.getCodigo());
        }
        
        var profesor = profesorRepository.findById(cursoDto.getProfesorId())
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + cursoDto.getProfesorId()));
        
        var carrera = carreraRepository.findById(cursoDto.getCarreraId())
                .orElseThrow(() -> new RuntimeException("Carrera no encontrada con ID: " + cursoDto.getCarreraId()));
        
        existingCurso.setNombre(cursoDto.getNombre());
        existingCurso.setCodigo(cursoDto.getCodigo());
        existingCurso.setDescripcion(cursoDto.getDescripcion());
        existingCurso.setCreditos(cursoDto.getCreditos());
        existingCurso.setSemestre(cursoDto.getSemestre());
        existingCurso.setProfesor(profesor);
        existingCurso.setCarrera(carrera);
        
        var updatedCurso = cursoRepository.save(existingCurso);
        return cursoMapper.toDto(updatedCurso);
    }
    
    public void deleteCurso(Long id) {
        if (!cursoRepository.findById(id).isPresent()) {
            throw new RuntimeException("Curso no encontrado con ID: " + id);
        }
        cursoRepository.deleteById(id);
    }
}
