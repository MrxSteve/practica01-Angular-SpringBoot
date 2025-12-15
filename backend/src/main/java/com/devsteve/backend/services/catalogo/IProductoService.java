package com.devsteve.backend.services.catalogo;

import com.devsteve.backend.models.dto.request.ProductoRequest;
import com.devsteve.backend.models.dto.request.update.UpdateProducto;
import com.devsteve.backend.models.dto.response.ProductoResponse;
import com.devsteve.backend.services.base.BaseServiceCrud;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IProductoService extends BaseServiceCrud<ProductoResponse, ProductoRequest, UpdateProducto> {
    Page<ProductoResponse> buscarPorNombre(String nombre, Pageable pageable);
    Page<ProductoResponse> buscarPorCategoria(Long categoriaId, Pageable pageable);
    Page<ProductoResponse> buscarPorEstado(Boolean estado, Pageable pageable);

    ProductoResponse cambiarEstado(Long id, Boolean nuevoEstado);
}
