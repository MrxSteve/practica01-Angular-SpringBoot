package com.devsteve.backend.models.dto.response;

import lombok.*;

@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class CategoriaResponse {
    private Long id;
    private String nombre;
}
