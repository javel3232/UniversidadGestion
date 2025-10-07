package com.example.universidad.application.services;

import com.example.universidad.application.dtos.EstudianteDto;
import com.example.universidad.application.mappers.EstudianteMapper;
import com.example.universidad.domain.repositories.CarreraRepository;
import com.example.universidad.domain.repositories.EstudianteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EstudianteService {
    
    private final EstudianteRepository estudianteRepository;
    private final CarreraRepository carreraRepository;
    private final EstudianteMapper estudianteMapper;
    
    public EstudianteDto createEstudiante(EstudianteDto estudianteDto) {
        if (estudianteRepository.findByEmail(estudianteDto.getEmail()).isPresent()) {
            throw new RuntimeException("Ya existe un estudiante con el email: " + estudianteDto.getEmail());
        }
        
        if (estudianteRepository.findByNumeroEstudiante(estudianteDto.getNumeroEstudiante()).isPresent()) {
            throw new RuntimeException("Ya existe un estudiante con el número: " + estudianteDto.getNumeroEstudiante());
        }
        
        var carrera = carreraRepository.findById(estudianteDto.getCarreraId())
                .orElseThrow(() -> new RuntimeException("Carrera no encontrada con ID: " + estudianteDto.getCarreraId()));
        
        var estudiante = estudianteMapper.toDomain(estudianteDto);
        estudiante.setCarrera(carrera);
        
        var savedEstudiante = estudianteRepository.save(estudiante);
        return estudianteMapper.toDto(savedEstudiante);
    }
    
    @Transactional(readOnly = true)
    public EstudianteDto getEstudianteById(Long id) {
        var estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));
        return estudianteMapper.toDto(estudiante);
    }
    
    @Transactional(readOnly = true)
    public List<EstudianteDto> getAllEstudiantes() {
        var estudiantes = estudianteRepository.findAll();
        return estudianteMapper.toDtoList(estudiantes);
    }
    
    @Transactional(readOnly = true)
    public List<EstudianteDto> getEstudiantesByCarrera(Long carreraId) {
        var estudiantes = estudianteRepository.findByCarreraId(carreraId);
        return estudianteMapper.toDtoList(estudiantes);
    }
    
    public EstudianteDto updateEstudiante(Long id, EstudianteDto estudianteDto) {
        var existingEstudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));
        
        var estudianteWithSameEmail = estudianteRepository.findByEmail(estudianteDto.getEmail());
        if (estudianteWithSameEmail.isPresent() && !estudianteWithSameEmail.get().getId().equals(id)) {
            throw new RuntimeException("Ya existe un estudiante con el email: " + estudianteDto.getEmail());
        }
        
        var estudianteWithSameNumber = estudianteRepository.findByNumeroEstudiante(estudianteDto.getNumeroEstudiante());
        if (estudianteWithSameNumber.isPresent() && !estudianteWithSameNumber.get().getId().equals(id)) {
            throw new RuntimeException("Ya existe un estudiante con el número: " + estudianteDto.getNumeroEstudiante());
        }
        
        var carrera = carreraRepository.findById(estudianteDto.getCarreraId())
                .orElseThrow(() -> new RuntimeException("Carrera no encontrada con ID: " + estudianteDto.getCarreraId()));
        
        existingEstudiante.setNombre(estudianteDto.getNombre());
        existingEstudiante.setApellido(estudianteDto.getApellido());
        existingEstudiante.setEmail(estudianteDto.getEmail());
        existingEstudiante.setTelefono(estudianteDto.getTelefono());
        existingEstudiante.setNumeroEstudiante(estudianteDto.getNumeroEstudiante());
        existingEstudiante.setFechaIngreso(estudianteDto.getFechaIngreso());
        existingEstudiante.setCarrera(carrera);
        
        var updatedEstudiante = estudianteRepository.save(existingEstudiante);
        return estudianteMapper.toDto(updatedEstudiante);
    }
    
    public void deleteEstudiante(Long id) {
        if (!estudianteRepository.findById(id).isPresent()) {
            throw new RuntimeException("Estudiante no encontrado con ID: " + id);
        }
        estudianteRepository.deleteById(id);
    }
}
