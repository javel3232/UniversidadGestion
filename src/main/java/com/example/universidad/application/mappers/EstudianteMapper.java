package com.example.universidad.application.mappers;

import com.example.universidad.application.dtos.EstudianteDto;
import com.example.universidad.domain.entities.Estudiante;
import com.example.universidad.infrastructure.entities.EstudianteEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CarreraMapper.class})
public interface EstudianteMapper {
    
    @Mapping(source = "carrera.id", target = "carreraId")
    @Mapping(source = "carrera.nombre", target = "carreraNombre")
    EstudianteDto toDto(Estudiante estudiante);
    
    @Mapping(source = "carreraId", target = "carrera.id")
    @Mapping(target = "matriculas", ignore = true)
    Estudiante toDomain(EstudianteDto estudianteDto);
    
    @Mapping(target = "matriculas", ignore = true)
    Estudiante toDomain(EstudianteEntity estudianteEntity);
    
    @Mapping(target = "matriculas", ignore = true)
    EstudianteEntity toEntity(Estudiante estudiante);
    
    List<EstudianteDto> toDtoList(List<Estudiante> estudiantes);
    List<Estudiante> toDomainList(List<EstudianteEntity> estudianteEntities);
}
