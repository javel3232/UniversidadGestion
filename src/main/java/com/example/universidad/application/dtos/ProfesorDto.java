package com.example.universidad.application.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfesorDto {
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
    
    @NotNull
    private Long areaId;
    
    private String areaNombre;
}
