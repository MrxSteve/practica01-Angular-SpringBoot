package com.devsteve.backend.services.catalogo;

import com.devsteve.backend.models.dto.request.ProductoPresentacionRequest;
import com.devsteve.backend.models.dto.request.update.UpdateProductoPresentacion;
import com.devsteve.backend.models.dto.response.ProductoPresentacionResponse;
import com.devsteve.backend.repositories.ProductoPresentacionRepository;
import com.devsteve.backend.repositories.ProductoRepository;
import com.devsteve.backend.utils.mappers.ProductoPresentacionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductoPresentacionServiceImpl implements IProductoPresentacionService {
    private final ProductoPresentacionRepository productoPresentacionRepository;
    private final ProductoRepository productoRepository;
    private final ProductoPresentacionMapper productoPresentacionMapper;

    @Override
    public ProductoPresentacionResponse crear(ProductoPresentacionRequest request) {
        return null;
    }

    @Override
    public ProductoPresentacionResponse actualizar(Long id, UpdateProductoPresentacion request) {
        return null;
    }

    @Override
    public void eliminar(Long id) {

    }

    @Override
    public Optional<ProductoPresentacionResponse> buscarPorId(Long id) {
        return Optional.empty();
    }

    @Override
    public Page<ProductoPresentacionResponse> listarTodos(Pageable pageable) {
        return null;
    }

    @Override
    public Page<ProductoPresentacionResponse> buscarPorProductoId(Long productoId, Pageable pageable) {
        return null;
    }

    @Override
    public Page<ProductoPresentacionResponse> buscarPorProductoNombre(String productoNombre, Pageable pageable) {
        return null;
    }

    @Override
    public Page<ProductoPresentacionResponse> buscarPorUnidadMedida(String unidadMedida, Pageable pageable) {
        return null;
    }

    @Override
    public Page<ProductoPresentacionResponse> buscarPorNombre(String nombre, Pageable pageable) {
        return null;
    }

    @Override
    public Page<ProductoPresentacionResponse> buscarPorEstado(Boolean estado, Pageable pageable) {
        return null;
    }

    @Override
    public ProductoPresentacionResponse buscarPorCodigoBarra(String codigoBarra) {
        return null;
    }

    @Override
    public ProductoPresentacionResponse buscarPorSku(String sku) {
        return null;
    }

    @Override
    public Page<ProductoPresentacionResponse> buscarPorRangoPrecioVenta(String min, String max, Pageable pageable) {
        return null;
    }

    @Override
    public Page<ProductoPresentacionResponse> buscarPorRangoPrecioCompra(String min, String max, Pageable pageable) {
        return null;
    }

    @Override
    public Page<ProductoPresentacionResponse> buscarPorStockMenorA(Integer stockMaximo, Pageable pageable) {
        return null;
    }

    @Override
    public Page<ProductoPresentacionResponse> buscarPorStockMayorA(Integer stockMinimo, Pageable pageable) {
        return null;
    }

    @Override
    public void eliminarPresentacionesDeProducto(Long productoId) {

    }

    @Override
    public ProductoPresentacionResponse cambiarEstado(Long id, Boolean nuevoEstado) {
        return null;
    }

    @Override
    public boolean existePorSku(String sku) {
        return false;
    }

    @Override
    public ProductoPresentacionResponse agregarStock(Long id, Integer cantidad) {
        return null;
    }

    @Override
    public ProductoPresentacionResponse reducirStock(Long id, Integer cantidad) {
        return null;
    }
}
