package com.devsteve.backend.repositories;

import com.devsteve.backend.models.entities.ImagenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ImagenRepository extends JpaRepository<ImagenEntity, Long> {
    List<ImagenEntity> findByProducto_Id(Long productoId);
    Optional<ImagenEntity> findByProducto_IdAndPrincipalTrue(Long productoId);
    long countByProducto_Id(Long productoId);
    void deleteAllByProducto_Id(Long productoId);
}
