package com.example.universidad.presentation.controllers;

import com.example.universidad.application.dtos.ProfesorDto;
import com.example.universidad.application.services.ProfesorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profesores")
@RequiredArgsConstructor
public class ProfesorController {
    
    private final ProfesorService profesorService;
    
    @PostMapping
    public ResponseEntity<ProfesorDto> createProfesor(@Valid @RequestBody ProfesorDto profesorDto) {
        var createdProfesor = profesorService.createProfesor(profesorDto);
        return new ResponseEntity<>(createdProfesor, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ProfesorDto> getProfesorById(@PathVariable Long id) {
        var profesor = profesorService.getProfesorById(id);
        return ResponseEntity.ok(profesor);
    }
    
    @GetMapping
    public ResponseEntity<List<ProfesorDto>> getAllProfesores() {
        var profesores = profesorService.getAllProfesores();
        return ResponseEntity.ok(profesores);
    }
    
    @GetMapping("/area/{areaId}")
    public ResponseEntity<List<ProfesorDto>> getProfesoresByArea(@PathVariable Long areaId) {
        var profesores = profesorService.getProfesoresByArea(areaId);
        return ResponseEntity.ok(profesores);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ProfesorDto> updateProfesor(@PathVariable Long id, @Valid @RequestBody ProfesorDto profesorDto) {
        var updatedProfesor = profesorService.updateProfesor(id, profesorDto);
        return ResponseEntity.ok(updatedProfesor);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfesor(@PathVariable Long id) {
        profesorService.deleteProfesor(id);
        return ResponseEntity.noContent().build();
    }
}
