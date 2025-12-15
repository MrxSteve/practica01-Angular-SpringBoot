package com.devsteve.backend.models.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "imagenes")
@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class ImagenEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String url;

    @Builder.Default
    private Boolean principal = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private ProductoEntity producto;
}
