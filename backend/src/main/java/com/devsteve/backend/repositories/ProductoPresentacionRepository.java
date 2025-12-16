package com.devsteve.backend.repositories;

import com.devsteve.backend.models.entities.ProductoPresentacionEntity;
import com.devsteve.backend.models.enums.UnidadMedida;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.Optional;

public interface ProductoPresentacionRepository extends JpaRepository<ProductoPresentacionEntity, Long> {
    Page<ProductoPresentacionEntity> findByProducto_Id(Long productoId, Pageable pageable);
    Page<ProductoPresentacionEntity> findByProducto_Nombre(String productoNombre, Pageable pageable);
    Page<ProductoPresentacionEntity> findByUnidadMedida(UnidadMedida unidadMedida, Pageable pageable);
    Page<ProductoPresentacionEntity> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);
    Page<ProductoPresentacionEntity> findByEstado(Boolean estado, Pageable pageable);

    Page<ProductoPresentacionEntity> findByPrecioVentaBetween(
            BigDecimal min,
            BigDecimal max,
            Pageable pageable
    );

    Page<ProductoPresentacionEntity> findByPrecioCompraBetween(
            BigDecimal min,
            BigDecimal max,
            Pageable pageable
    );

    Page<ProductoPresentacionEntity> findByStockLessThanEqual(Integer stockMaximo, Pageable pageable);
    Page<ProductoPresentacionEntity> findByStockGreaterThan(Integer stockMinimo, Pageable pageable);

    Optional<ProductoPresentacionEntity> findByCodigoBarra(String codigoBarra);
    Optional<ProductoPresentacionEntity> findBySku(String sku);

    Optional<ProductoPresentacionEntity> findByNombreIgnoreCase(String nombre);
    boolean existsByNombreIgnoreCase(String nombre);
    boolean existsBySku(String sku);
    boolean existsByCodigoBarra(String codigoBarra);

    void deleteAllByProducto_Id(Long productoId);
}
