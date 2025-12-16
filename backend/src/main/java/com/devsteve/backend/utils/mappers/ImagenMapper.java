package com.devsteve.backend.utils.mappers;

import com.devsteve.backend.models.dto.response.ImagenResponse;
import com.devsteve.backend.models.entities.ImagenEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface ImagenMapper {
    @Mapping(source = "producto.id", target = "productoId")
    ImagenResponse toResponse(ImagenEntity entity);
}
