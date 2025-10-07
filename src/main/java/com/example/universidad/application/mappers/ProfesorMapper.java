package com.example.universidad.application.mappers;

import com.example.universidad.application.dtos.ProfesorDto;
import com.example.universidad.domain.entities.Profesor;
import com.example.universidad.infrastructure.entities.ProfesorEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {AreaMapper.class})
public interface ProfesorMapper {
    
    @Mapping(source = "area.id", target = "areaId")
    @Mapping(source = "area.nombre", target = "areaNombre")
    ProfesorDto toDto(Profesor profesor);
    
    @Mapping(source = "areaId", target = "area.id")
    @Mapping(target = "cursos", ignore = true)
    Profesor toDomain(ProfesorDto profesorDto);
    
    @Mapping(target = "cursos", ignore = true)
    Profesor toDomain(ProfesorEntity profesorEntity);
    
    @Mapping(target = "cursos", ignore = true)
    ProfesorEntity toEntity(Profesor profesor);
    
    List<ProfesorDto> toDtoList(List<Profesor> profesores);
    List<Profesor> toDomainList(List<ProfesorEntity> profesorEntities);
}
