package com.example.universidad.application.mappers;

import com.example.universidad.application.dtos.AreaDto;
import com.example.universidad.domain.entities.Area;
import com.example.universidad.infrastructure.entities.AreaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AreaMapper {
    
    AreaDto toDto(Area area);
    
    @Mapping(target = "profesores", ignore = true)
    Area toDomain(AreaDto areaDto);
    
    @Mapping(target = "profesores", ignore = true)
    Area toDomain(AreaEntity areaEntity);
    
    @Mapping(target = "profesores", ignore = true)
    AreaEntity toEntity(Area area);
    
    List<AreaDto> toDtoList(List<Area> areas);
    List<Area> toDomainList(List<AreaEntity> areaEntities);
}
