package com.devsteve.backend.services.catalogo;

import com.devsteve.backend.models.dto.request.ProductoPresentacionRequest;
import com.devsteve.backend.models.dto.request.update.UpdateProductoPresentacion;
import com.devsteve.backend.models.dto.response.ProductoPresentacionResponse;
import com.devsteve.backend.services.base.BaseServiceCrud;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IProductoPresentacionService extends BaseServiceCrud<ProductoPresentacionResponse,
        ProductoPresentacionRequest, UpdateProductoPresentacion> {
    Page<ProductoPresentacionResponse> buscarPorProductoId(Long productoId, Pageable pageable);
    Page<ProductoPresentacionResponse> buscarPorProductoNombre(String productoNombre, Pageable pageable);
    Page<ProductoPresentacionResponse> buscarPorUnidadMedida(String unidadMedida, Pageable pageable);

    Page<ProductoPresentacionResponse> buscarPorNombre(String nombre, Pageable pageable);
    Page<ProductoPresentacionResponse> buscarPorEstado(Boolean estado, Pageable pageable);

    ProductoPresentacionResponse buscarPorCodigoBarra(String codigoBarra);
    ProductoPresentacionResponse buscarPorSku(String sku);

    Page<ProductoPresentacionResponse> buscarPorRangoPrecioVenta(
            String min,
            String max,
            Pageable pageable
    );
    Page<ProductoPresentacionResponse> buscarPorRangoPrecioCompra(
            String min,
            String max,
            Pageable pageable
    );

    Page<ProductoPresentacionResponse> buscarPorStockMenorA(Integer stockMaximo, Pageable pageable);
    Page<ProductoPresentacionResponse> buscarPorStockMayorA(Integer stockMinimo, Pageable pageable);

    void eliminarPresentacionesDeProducto(Long productoId);
    ProductoPresentacionResponse cambiarEstado(Long id, Boolean nuevoEstado);

    boolean existePorSku(String sku);
    ProductoPresentacionResponse agregarStock(Long id, Integer cantidad);
    ProductoPresentacionResponse reducirStock(Long id, Integer cantidad);
}
