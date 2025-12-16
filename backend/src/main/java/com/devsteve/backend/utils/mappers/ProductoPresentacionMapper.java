package com.devsteve.backend.utils.mappers;

import com.devsteve.backend.models.dto.request.ProductoPresentacionRequest;
import com.devsteve.backend.models.dto.request.update.UpdateProductoPresentacion;
import com.devsteve.backend.models.dto.response.ProductoPresentacionResponse;
import com.devsteve.backend.models.entities.ProductoPresentacionEntity;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface ProductoPresentacionMapper {
    @Mapping(source = "producto.id", target = "productoId")
    @Mapping(source = "producto.nombre", target = "nombreProducto")
    ProductoPresentacionResponse toResponse(ProductoPresentacionEntity entity);

    @Mapping(target = "producto", ignore = true)
    ProductoPresentacionEntity toEntity(ProductoPresentacionRequest request);

    @Mapping(target = "producto", ignore = true)
    void updateEntity(@MappingTarget ProductoPresentacionEntity entity, UpdateProductoPresentacion updateProductoPresentacion);
}
