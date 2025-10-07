package com.example.universidad.application.services;

import com.example.universidad.application.dtos.ProfesorDto;
import com.example.universidad.application.mappers.ProfesorMapper;
import com.example.universidad.domain.repositories.AreaRepository;
import com.example.universidad.domain.repositories.ProfesorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProfesorService {
    
    private final ProfesorRepository profesorRepository;
    private final AreaRepository areaRepository;
    private final ProfesorMapper profesorMapper;
    
    public ProfesorDto createProfesor(ProfesorDto profesorDto) {
        if (profesorRepository.findByEmail(profesorDto.getEmail()).isPresent()) {
            throw new RuntimeException("Ya existe un profesor con el email: " + profesorDto.getEmail());
        }
        
        var area = areaRepository.findById(profesorDto.getAreaId())
                .orElseThrow(() -> new RuntimeException("Área no encontrada con ID: " + profesorDto.getAreaId()));
        
        var profesor = profesorMapper.toDomain(profesorDto);
        profesor.setArea(area);
        
        var savedProfesor = profesorRepository.save(profesor);
        return profesorMapper.toDto(savedProfesor);
    }
    
    @Transactional(readOnly = true)
    public ProfesorDto getProfesorById(Long id) {
        var profesor = profesorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + id));
        return profesorMapper.toDto(profesor);
    }
    
    @Transactional(readOnly = true)
    public List<ProfesorDto> getAllProfesores() {
        var profesores = profesorRepository.findAll();
        return profesorMapper.toDtoList(profesores);
    }
    
    @Transactional(readOnly = true)
    public List<ProfesorDto> getProfesoresByArea(Long areaId) {
        var profesores = profesorRepository.findByAreaId(areaId);
        return profesorMapper.toDtoList(profesores);
    }
    
    public ProfesorDto updateProfesor(Long id, ProfesorDto profesorDto) {
        var existingProfesor = profesorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + id));
        
        var profesorWithSameEmail = profesorRepository.findByEmail(profesorDto.getEmail());
        if (profesorWithSameEmail.isPresent() && !profesorWithSameEmail.get().getId().equals(id)) {
            throw new RuntimeException("Ya existe un profesor con el email: " + profesorDto.getEmail());
        }
        
        var area = areaRepository.findById(profesorDto.getAreaId())
                .orElseThrow(() -> new RuntimeException("Área no encontrada con ID: " + profesorDto.getAreaId()));
        
        existingProfesor.setNombre(profesorDto.getNombre());
        existingProfesor.setApellido(profesorDto.getApellido());
        existingProfesor.setEmail(profesorDto.getEmail());
        existingProfesor.setTelefono(profesorDto.getTelefono());
        existingProfesor.setArea(area);
        
        var updatedProfesor = profesorRepository.save(existingProfesor);
        return profesorMapper.toDto(updatedProfesor);
    }
    
    public void deleteProfesor(Long id) {
        if (!profesorRepository.findById(id).isPresent()) {
            throw new RuntimeException("Profesor no encontrado con ID: " + id);
        }
        profesorRepository.deleteById(id);
    }
}
