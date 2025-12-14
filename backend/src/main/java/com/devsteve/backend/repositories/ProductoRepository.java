package com.devsteve.backend.repositories;

import com.devsteve.backend.models.entities.ProductoEntity;
import com.devsteve.backend.models.enums.TipoManejoStock;
import com.devsteve.backend.models.enums.UnidadMedida;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface ProductoRepository extends JpaRepository<ProductoEntity, Long> {
    Page<ProductoEntity> findAll(Pageable pageable);
    Page<ProductoEntity> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);
    Page<ProductoEntity> findByCategoria_Id(Long categoriaId, Pageable pageable);
    Page<ProductoEntity> findByCategoria_IdAndEstado(Long categoriaId, Boolean estado, Pageable pageable);
    Page<ProductoEntity> findByEstado(Boolean estado, Pageable pageable);

    Page<ProductoEntity> findByUnidadBase(UnidadMedida unidadBase, Pageable pageable);
    Page<ProductoEntity> findByTipoManejoStock(TipoManejoStock tipoManejoStock, Pageable pageable);

    @Query("SELECT p FROM ProductoEntity p WHERE DATE(p.createdAt) = :fecha")
    Page<ProductoEntity> findByCreatedAtDate(@Param("fecha") LocalDate fecha, Pageable pageable);

    @Query("SELECT p FROM ProductoEntity p WHERE DATE(p.createdAt) BETWEEN :fechaInicio AND :fechaFin")
    Page<ProductoEntity> findByCreatedAtDateBetween(@Param("fechaInicio") LocalDate fechaInicio,
                                                    @Param("fechaFin") LocalDate fechaFin,
                                                    Pageable pageable);
}
