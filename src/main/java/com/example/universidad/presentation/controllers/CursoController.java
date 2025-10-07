package com.example.universidad.presentation.controllers;

import com.example.universidad.application.dtos.CursoDto;
import com.example.universidad.application.services.CursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
@RequiredArgsConstructor
public class CursoController {
    
    private final CursoService cursoService;
    
    @PostMapping
    public ResponseEntity<CursoDto> createCurso(@Valid @RequestBody CursoDto cursoDto) {
        var createdCurso = cursoService.createCurso(cursoDto);
        return new ResponseEntity<>(createdCurso, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CursoDto> getCursoById(@PathVariable Long id) {
        var curso = cursoService.getCursoById(id);
        return ResponseEntity.ok(curso);
    }
    
    @GetMapping
    public ResponseEntity<List<CursoDto>> getAllCursos() {
        var cursos = cursoService.getAllCursos();
        return ResponseEntity.ok(cursos);
    }
    
    @GetMapping("/carrera/{carreraId}")
    public ResponseEntity<List<CursoDto>> getCursosByCarrera(@PathVariable Long carreraId) {
        var cursos = cursoService.getCursosByCarrera(carreraId);
        return ResponseEntity.ok(cursos);
    }
    
    @GetMapping("/profesor/{profesorId}")
    public ResponseEntity<List<CursoDto>> getCursosByProfesor(@PathVariable Long profesorId) {
        var cursos = cursoService.getCursosByProfesor(profesorId);
        return ResponseEntity.ok(cursos);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CursoDto> updateCurso(@PathVariable Long id, @Valid @RequestBody CursoDto cursoDto) {
        var updatedCurso = cursoService.updateCurso(id, cursoDto);
        return ResponseEntity.ok(updatedCurso);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCurso(@PathVariable Long id) {
        cursoService.deleteCurso(id);
        return ResponseEntity.noContent().build();
    }
}
