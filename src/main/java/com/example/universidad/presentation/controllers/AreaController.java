package com.example.universidad.presentation.controllers;

import com.example.universidad.application.dtos.AreaDto;
import com.example.universidad.application.services.AreaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/areas")
@RequiredArgsConstructor
public class AreaController {
    
    private final AreaService areaService;
    
    @PostMapping
    public ResponseEntity<AreaDto> createArea(@Valid @RequestBody AreaDto areaDto) {
        var createdArea = areaService.createArea(areaDto);
        return new ResponseEntity<>(createdArea, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<AreaDto> getAreaById(@PathVariable Long id) {
        var area = areaService.getAreaById(id);
        return ResponseEntity.ok(area);
    }
    
    @GetMapping
    public ResponseEntity<List<AreaDto>> getAllAreas() {
        var areas = areaService.getAllAreas();
        return ResponseEntity.ok(areas);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<AreaDto> updateArea(@PathVariable Long id, @Valid @RequestBody AreaDto areaDto) {
        var updatedArea = areaService.updateArea(id, areaDto);
        return ResponseEntity.ok(updatedArea);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArea(@PathVariable Long id) {
        areaService.deleteArea(id);
        return ResponseEntity.noContent().build();
    }
}
