package com.devsteve.backend.models.entities;

import com.devsteve.backend.models.enums.TipoPromocion;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "promociones")
@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class PromocionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 150, nullable = false)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_promocion", length = 30, nullable = false)
    private TipoPromocion tipoPromocion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "presentacion_id", nullable = false)
    private ProductoPresentacionEntity presentacion;

    /**
     * Cantidad minima requerida para aplicar la promocion.
     * Ejemplo: Para "2 x $3" -> cantidadMinima = 2
     */
    @Column(name = "cantidad_minima")
    private Integer cantidadMinima;

    /**
     * Precio fijo del combo.
     * Ejemplo: Para "2 x $3" -> precioCombo = 3.00
     */
    @Column(name = "precio_combo", precision = 10, scale = 2)
    private BigDecimal precioCombo;

    /**
     * Porcentaje de descuento a aplicar (0-100).
     * Ejemplo: Para "20% OFF" -> porcentajeDescuento = 20.00
     */
    @Column(name = "porcentaje_descuento", precision = 5, scale = 2)
    private BigDecimal porcentajeDescuento;

    /**
     * Monto fijo de descuento por unidad.
     * Ejemplo: Para "$0.50 OFF" -> montoDescuento = 0.50
     */
    @Column(name = "monto_descuento", precision = 10, scale = 2)
    private BigDecimal montoDescuento;

    /**
     * Cantidad que se lleva el cliente.
     * Ejemplo: Para "3x2" -> cantidadLleva = 3
     */
    @Column(name = "cantidad_lleva")
    private Integer cantidadLleva;

    /**
     * Cantidad que paga el cliente.
     * Ejemplo: Para "3x2" -> cantidadPaga = 2
     */
    @Column(name = "cantidad_paga")
    private Integer cantidadPaga;

    /**
     * Cantidad minima para activar el precio de mayoreo.
     * Ejemplo: Para "6+ unidades a $1.50 c/u" -> cantidadMayoreoMinima = 6
     */
    @Column(name = "cantidad_mayoreo_minima")
    private Integer cantidadMayoreoMinima;

    /**
     * Precio unitario cuando se alcanza el mayoreo.
     * Ejemplo: Para "6+ unidades a $1.50 c/u" -> precioUnitarioMayoreo = 1.50
     */
    @Column(name = "precio_unitario_mayoreo", precision = 10, scale = 2)
    private BigDecimal precioUnitarioMayoreo;

    @Column(name = "fecha_inicio")
    private LocalDateTime fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDateTime fechaFin;

    @Builder.Default
    @Column(nullable = false)
    private Boolean estado = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
