package com.devsteve.backend.models.dto.response;

import com.devsteve.backend.models.enums.UnidadMedida;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class ProductoResponse {
    private Long id;
    private String nombre;
    private String marca;
    private UnidadMedida unidadBase;
    private Boolean estado;
    private String nombreCategoria;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private List<ImagenResponse> imagenes;
}
