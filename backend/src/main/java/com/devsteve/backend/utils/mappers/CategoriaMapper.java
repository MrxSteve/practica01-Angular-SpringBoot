package com.devsteve.backend.utils.mappers;

import com.devsteve.backend.models.dto.request.CategoriaRequest;
import com.devsteve.backend.models.dto.response.CategoriaResponse;
import com.devsteve.backend.models.entities.CategoriaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface CategoriaMapper {
    CategoriaResponse toResponse(CategoriaEntity entity);
    CategoriaEntity toEntity(CategoriaRequest request);

    void updateEntity(@MappingTarget CategoriaEntity entity, CategoriaRequest request);
}
