package com.devsteve.backend.models.dto.response;

import com.devsteve.backend.models.enums.UnidadMedida;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class ProductoPresentacionResponse {
    private Long id;
    private String sku;
    private String nombre;
    private String descripcion;

    private Long productoId;
    private String nombreProducto;

    private BigDecimal cantidad;
    private UnidadMedida unidadMedida;
    private BigDecimal precioCompra;
    private BigDecimal precioVenta;
    private Integer stock;
    private Integer stockMinimo;
    private String codigoBarra;

    private Boolean estado;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
