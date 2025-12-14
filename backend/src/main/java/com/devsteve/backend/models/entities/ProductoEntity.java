package com.devsteve.backend.models.entities;

import com.devsteve.backend.models.enums.TipoManejoStock;
import com.devsteve.backend.models.enums.UnidadMedida;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "productos")
@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class ProductoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(name = "unidad_base", length = 20, nullable = false)
    @Builder.Default
    private UnidadMedida unidadBase = UnidadMedida.UNIDAD;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_manejo_stock", length = 20, nullable = false)
    @Builder.Default
    private TipoManejoStock tipoManejoStock = TipoManejoStock.POR_PRODUCTO;

    @Builder.Default
    private Boolean estado = true;

    @Builder.Default
    private Integer stock = 0;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    private CategoriaEntity categoria;

    @OneToMany(mappedBy = "producto", fetch = FetchType.LAZY,
               cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ImagenEntity> imagenes = new ArrayList<>();

    @OneToMany(mappedBy = "producto", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ProductoPresentacionEntity> presentaciones = new ArrayList<>();
}
