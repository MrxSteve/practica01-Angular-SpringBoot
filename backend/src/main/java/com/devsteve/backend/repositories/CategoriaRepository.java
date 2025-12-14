package com.devsteve.backend.repositories;

import com.devsteve.backend.models.entities.CategoriaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoriaRepository extends JpaRepository<CategoriaEntity, Long> {
    Optional<CategoriaEntity> findByNombreIgnoreCase(String nombre);
    Page<CategoriaEntity> findAll(Pageable pageable);

    boolean existsByNombre(String nombre);
}
