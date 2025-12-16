package com.devsteve.backend.models.dto.request;

import com.devsteve.backend.models.enums.UnidadMedida;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class ProductoPresentacionRequest {
    @NotBlank(message = "El SKU es requerido")
    @Size(max = 50, message = "El SKU no puede tener más de 50 caracteres")
    private String sku;

    @NotBlank(message = "El nombre es requerido")
    @Size(max = 100, message = "El nombre no puede tener más de 100 caracteres")
    private String nombre;

    private String descripcion;

    @NotNull(message = "El producto es requerido")
    @Positive
    private Long productoId;

    @NotNull(message = "La cantidad es requerida")
    @DecimalMin(value = "0.001", message = "La cantidad debe ser mayor a 0")
    @Positive(message = "La cantidad debe ser un valor positivo")
    private BigDecimal cantidad;

    @NotNull(message = "La unidad de medida es requerida")
    private UnidadMedida unidadMedida;

    @NotNull(message = "El precio de compra es requerido")
    @DecimalMin(value = "0.0", message = "El precio de compra no puede ser negativo")
    @Positive(message = "El precio de compra debe ser un valor positivo")
    private BigDecimal precioCompra;

    @NotNull(message = "El precio de venta es requerido")
    @DecimalMin(value = "0.0", message = "El precio de venta no puede ser negativo")
    @Positive(message = "El precio de venta debe ser un valor positivo")
    private BigDecimal precioVenta;

    @NotNull(message = "El stock es requerido")
    @Min(value = 0, message = "El stock no puede ser negativo")
    @Positive(message = "El stock debe ser un valor positivo")
    private Integer stock;

    @Min(value = 0, message = "El stock mínimo no puede ser negativo")
    @Positive(message = "El stock mínimo debe ser un valor positivo")
    private Integer stockMinimo;

    private String codigoBarra;
}
