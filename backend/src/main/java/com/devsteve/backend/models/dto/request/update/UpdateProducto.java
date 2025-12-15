package com.devsteve.backend.models.dto.request.update;

import com.devsteve.backend.models.enums.UnidadMedida;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class UpdateProducto {
    @Size(max = 100, message = "El nombre debe tener como máximo 100 caracteres.")
    private String nombre;

    @Size(max = 50, message = "La marca no debe exceder los 50 caracteres.")
    private String marca;

    private UnidadMedida unidadBase;

    @Positive(message = "El ID de la categoria debe ser un número positivo.")
    private Long categoriaId;
}
