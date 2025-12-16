package com.devsteve.backend.models.dto.request.update;

import com.devsteve.backend.models.enums.UnidadMedida;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class UpdateProductoPresentacion {
    @Size(max = 50, message = "El SKU no puede tener más de 50 caracteres")
    private String sku;

    @Size(max = 100, message = "El nombre no puede tener más de 100 caracteres")
    private String nombre;

    private String descripcion;

    @DecimalMin(value = "0.001", message = "La cantidad debe ser mayor a 0")
    @Positive(message = "La cantidad debe ser un valor positivo")
    private BigDecimal cantidad;

    private UnidadMedida unidadMedida;

    @DecimalMin(value = "0.0", message = "El precio de compra no puede ser negativo")
    @Positive(message = "El precio de compra debe ser un valor positivo")
    private BigDecimal precioCompra;

    @DecimalMin(value = "0.0", message = "El precio de venta no puede ser negativo")
    @Positive(message = "El precio de venta debe ser un valor positivo")
    private BigDecimal precioVenta;

    @Min(value = 0, message = "El stock no puede ser negativo")
    @Positive(message = "El stock debe ser un valor positivo")
    private Integer stock;

    @Min(value = 0, message = "El stock mínimo no puede ser negativo")
    @Positive(message = "El stock mínimo debe ser un valor positivo")
    private Integer stockMinimo;

    private String codigoBarra;
}
