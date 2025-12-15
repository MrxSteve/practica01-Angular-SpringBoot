package com.devsteve.backend.repositories;

import com.devsteve.backend.models.entities.ProductoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductoRepository extends JpaRepository<ProductoEntity, Long> {
    Page<ProductoEntity> findAll(Pageable pageable);
    Page<ProductoEntity> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);
    Page<ProductoEntity> findByCategoria_Id(Long categoriaId, Pageable pageable);
    Page<ProductoEntity> findByEstado(Boolean estado, Pageable pageable);
    Optional<ProductoEntity> findByNombreIgnoreCase(String nombre);

    boolean existsByNombreIgnoreCase(String nombre);

    long countByCategoria_Id(Long categoriaId);
    long countByEstado(Boolean estado);
}
