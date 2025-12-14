package com.devsteve.backend.services.catalogo;

import com.devsteve.backend.models.dto.request.CategoriaRequest;
import com.devsteve.backend.models.dto.response.CategoriaResponse;
import com.devsteve.backend.models.entities.CategoriaEntity;
import com.devsteve.backend.repositories.CategoriaRepository;
import com.devsteve.backend.utils.mappers.CategoriaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements ICategoriaService{
    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    @Override
    @Transactional
    public CategoriaResponse crear(CategoriaRequest request) {
        String nombreCategoria = request.getNombre();

        if (categoriaRepository.existsByNombre(nombreCategoria)) {
            throw new RuntimeException("Ya existe una categoria con el nombre: " + nombreCategoria);
        }

        CategoriaEntity entity = categoriaMapper.toEntity(request);
        CategoriaEntity savedEntity = categoriaRepository.save(entity);

        return categoriaMapper.toResponse(savedEntity);
    }

    @Override
    @Transactional
    public CategoriaResponse actualizar(Long id, CategoriaRequest request) {
        CategoriaEntity entity = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el categoria con el id: " + id));

        String nombreCategoria = request.getNombre();
        Optional<CategoriaEntity> categoriaExistente = categoriaRepository.findByNombreIgnoreCase(nombreCategoria);

        if (categoriaExistente.isPresent() && !categoriaExistente.get().getId().equals(id)) {
            throw new RuntimeException("Ya existe una categoria con el nombre: " + nombreCategoria);
        }

        categoriaMapper.updateEntity(entity, request);
        CategoriaEntity categoriaActualizada = categoriaRepository.save(entity);

        return categoriaMapper.toResponse(categoriaActualizada);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        this.buscarPorId(id);
        categoriaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CategoriaResponse> buscarPorId(Long id) {
        CategoriaEntity entity = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria con id: " + id + " no encontrada."));
        return Optional.of(categoriaMapper.toResponse(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CategoriaResponse> listarTodos(Pageable pageable) {
        return categoriaRepository.findAll(pageable)
                .map(categoriaMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CategoriaResponse> buscarPorNombre(String nombre) {
        CategoriaEntity entity = categoriaRepository.findByNombreIgnoreCase(nombre)
                .orElseThrow(() -> new RuntimeException("Categoria con nombre: " + nombre + " no encontrada."));

        return Optional.of(categoriaMapper.toResponse(entity));
    }
}
