package com.devsteve.backend.models.dto.request;

import com.devsteve.backend.models.enums.UnidadMedida;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class ProductoRequest {
    @NotBlank(message = "El nombre es requerido.")
    @Size(min = 1, max = 100, message = "El nombre debe tener entre 1 y 100 caracteres.")
    private String nombre;

    @Size(max = 50, message = "La marca no debe exceder los 50 caracteres.")
    private String marca;

    @NotNull(message = "La unidad de medida es requerida.")
    private UnidadMedida unidadBase;

    @NotNull(message = "El ID de la categoria es requerido.")
    @Positive(message = "El ID de la categoria debe ser un número positivo.")
    private Long categoriaId;
}
