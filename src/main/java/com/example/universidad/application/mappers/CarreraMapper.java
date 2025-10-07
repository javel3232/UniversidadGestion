package com.example.universidad.application.mappers;

import com.example.universidad.application.dtos.CarreraDto;
import com.example.universidad.domain.entities.Carrera;
import com.example.universidad.infrastructure.entities.CarreraEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CarreraMapper {
    
    CarreraDto toDto(Carrera carrera);
    
    @Mapping(target = "cursos", ignore = true)
    @Mapping(target = "estudiantes", ignore = true)
    Carrera toDomain(CarreraDto carreraDto);
    
    @Mapping(target = "cursos", ignore = true)
    @Mapping(target = "estudiantes", ignore = true)
    Carrera toDomain(CarreraEntity carreraEntity);
    
    @Mapping(target = "cursos", ignore = true)
    @Mapping(target = "estudiantes", ignore = true)
    CarreraEntity toEntity(Carrera carrera);
    
    List<CarreraDto> toDtoList(List<Carrera> carreras);
    List<Carrera> toDomainList(List<CarreraEntity> carreraEntities);
}
