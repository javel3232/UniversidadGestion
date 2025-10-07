package com.example.universidad.application.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteDto {
    private Long id;
    
    @NotBlank
    @Size(max = 50)
    private String nombre;
    
    @NotBlank
    @Size(max = 50)
    private String apellido;
    
    @NotBlank
    @Email
    private String email;
    
    @Size(max = 15)
    private String telefono;
    
    @NotBlank
    @Size(max = 20)
    private String numeroEstudiante;
    
    @NotNull
    private LocalDate fechaIngreso;
    
    @NotNull
    private Long carreraId;
    
    private String carreraNombre;
}
