package com.devsteve.backend.models.dto.response;

import lombok.*;

@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class ImagenResponse {
    private Long id;
    private String url;
    private Boolean principal;
    private Long productoId;
}
