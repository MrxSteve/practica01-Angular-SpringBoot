package com.devsteve.backend.services.catalogo;

import com.devsteve.backend.models.dto.request.ProductoRequest;
import com.devsteve.backend.models.dto.request.update.UpdateProducto;
import com.devsteve.backend.models.dto.response.ProductoResponse;
import com.devsteve.backend.models.entities.CategoriaEntity;
import com.devsteve.backend.models.entities.ProductoEntity;
import com.devsteve.backend.repositories.CategoriaRepository;
import com.devsteve.backend.repositories.ProductoRepository;
import com.devsteve.backend.utils.mappers.ProductoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements IProductoService {
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProductoMapper productoMapper;

    @Override
    @Transactional
    public ProductoResponse crear(ProductoRequest request) {
        String nombreProducto = request.getNombre();

        if (productoRepository.existsByNombreIgnoreCase(nombreProducto)) {
            throw new RuntimeException("Ya existe un producto con el nombre: " + nombreProducto);
        }

        CategoriaEntity categoria = categoriaRepository.findById(request.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("No existe la categoria con el id: " + request.getCategoriaId()));

        ProductoEntity entity = productoMapper.toEntity(request);
        entity.setCategoria(categoria);
        entity.setEstado(true);

        ProductoEntity savedEntity = productoRepository.save(entity);

        return productoMapper.toResponse(savedEntity);
    }

    @Override
    @Transactional
    public ProductoResponse actualizar(Long id, UpdateProducto request) {
        ProductoEntity producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el producto con el id: " + id));

        String nombreProducto = request.getNombre();
        if (request.getNombre() != null) {
            Optional<ProductoEntity> productoExistente = productoRepository.findByNombreIgnoreCase(nombreProducto);
            if (productoExistente.isPresent() && !productoExistente.get().getId().equals(id)) {
                throw new RuntimeException("Ya existe un producto con el nombre: " + nombreProducto);
            }
        }

        if (request.getCategoriaId() != null) {
            CategoriaEntity categoria = categoriaRepository.findById(request.getCategoriaId())
                    .orElseThrow(() -> new RuntimeException("No existe la categoria con el id: " + request.getCategoriaId()));
            producto.setCategoria(categoria);
        }

        productoMapper.updateEntity(producto, request);
        ProductoEntity productoActualizado = productoRepository.save(producto);

        return productoMapper.toResponse(productoActualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        this.buscarPorId(id);
        productoRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductoResponse> buscarPorId(Long id) {
        ProductoEntity entity = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el producto con el id: " + id));
        return Optional.of(productoMapper.toResponse(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductoResponse> listarTodos(Pageable pageable) {
        return productoRepository.findAll(pageable)
                .map(productoMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductoResponse> buscarPorNombre(String nombre, Pageable pageable) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre, pageable)
                .map(productoMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductoResponse> buscarPorCategoria(Long categoriaId, Pageable pageable) {
        return productoRepository.findByCategoria_Id(categoriaId, pageable)
                .map(productoMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductoResponse> buscarPorEstado(Boolean estado, Pageable pageable) {
        return productoRepository.findByEstado(estado, pageable)
                .map(productoMapper::toResponse);
    }

    @Override
    @Transactional
    public ProductoResponse cambiarEstado(Long id, Boolean nuevoEstado) {
        ProductoEntity entity = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el producto con el id: " + id));

        entity.setEstado(nuevoEstado);

        ProductoEntity updatedEntity = productoRepository.save(entity);

        return productoMapper.toResponse(updatedEntity);
    }
}
