package com.example.universidad.application.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CursoDto {
    private Long id;
    
    @NotBlank
    @Size(max = 100)
    private String nombre;
    
    @NotBlank
    @Size(max = 10)
    private String codigo;
    
    @Size(max = 500)
    private String descripcion;
    
    @NotNull
    @Min(value = 1)
    private Integer creditos;
    
    @NotNull
    @Min(value = 1)
    private Integer semestre;
    
    @NotNull
    private Long profesorId;
    
    @NotNull
    private Long carreraId;
    
    private String profesorNombre;
    private String carreraNombre;
}
