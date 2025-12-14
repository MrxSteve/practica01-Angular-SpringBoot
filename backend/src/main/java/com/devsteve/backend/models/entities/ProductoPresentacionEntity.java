package com.devsteve.backend.models.entities;

import com.devsteve.backend.models.enums.UnidadMedida;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "producto_presentaciones")
@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class ProductoPresentacionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private ProductoEntity producto;

    @Column(name = "cantidad_en_unidad_base",
            precision = 10, scale = 3, nullable = false)
    @Builder.Default
    private BigDecimal cantidadEnUnidadBase = BigDecimal.ONE;

    @Enumerated(EnumType.STRING)
    @Column(name = "unidad_medida", length = 20, nullable = false)
    @Builder.Default
    private UnidadMedida unidadMedida = UnidadMedida.UNIDAD;

    @Column(nullable = false, precision = 10, scale = 2)
    @Builder.Default
    private BigDecimal precioCompra = BigDecimal.ZERO;

    @Column(nullable = false, precision = 10, scale = 2)
    @Builder.Default
    private BigDecimal precioVenta = BigDecimal.ZERO;

    @Builder.Default
    private Integer stock = 0;

    @Column(length = 50)
    private String codigoBarra;

    @Builder.Default
    private Boolean estado = true;
}
