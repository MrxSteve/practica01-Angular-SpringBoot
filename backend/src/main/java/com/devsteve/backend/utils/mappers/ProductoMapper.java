package com.devsteve.backend.utils.mappers;

import com.devsteve.backend.models.dto.request.ProductoRequest;
import com.devsteve.backend.models.dto.request.update.UpdateProducto;
import com.devsteve.backend.models.dto.response.ProductoResponse;
import com.devsteve.backend.models.entities.ProductoEntity;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        uses = {ImagenMapper.class},
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface ProductoMapper {
    @Mapping(source = "categoria.nombre", target = "nombreCategoria")
    ProductoResponse toResponse(ProductoEntity entity);

    @Mapping(target = "categoria", ignore = true)
    ProductoEntity toEntity(ProductoRequest request);

    @Mapping(target = "categoria", ignore = true)
    void updateEntity(@MappingTarget ProductoEntity entity, UpdateProducto updateProducto);
}
