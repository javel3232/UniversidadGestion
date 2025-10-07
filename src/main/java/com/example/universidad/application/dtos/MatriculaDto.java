package com.example.universidad.application.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatriculaDto {
    private Long id;
    
    @NotNull
    private Long estudianteId;
    
    @NotNull
    private Long cursoId;
    
    @NotNull
    private LocalDate fechaMatricula;
    
    @NotNull
    @Size(max = 20)
    private String estado;
    
    @DecimalMin(value = "0.0")
    @DecimalMax(value = "5.0")
    private Double calificacion;
    
    @Size(max = 500)
    private String observaciones;
    

    private String estudianteNombre;
    private String estudianteNumero;
    private String cursoNombre;
    private String cursoCodigo;
}
