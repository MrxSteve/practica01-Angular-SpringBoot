package com.devsteve.backend.controllers;

import com.devsteve.backend.models.dto.response.ImagenResponse;
import com.devsteve.backend.services.images.IImagenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.util.List;

@RestController
@RequestMapping("/api/imagenes/producto")
@RequiredArgsConstructor
public class ImagenController {
    private final IImagenService imagenService;

    @Operation(
            summary = "Subir imagen de producto",
            description = "Sube una imagen para un producto. Formatos permitidos: JPG, PNG, WEBP. Tamaño máximo: 5MB. Máximo 5 imágenes por producto."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Imagen subida exitosamente"),
            @ApiResponse(responseCode = "400", description = "Archivo inválido o límite excedido"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @PostMapping(value = "/{productoId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ImagenResponse> subirImagen(
            @Parameter(description = "ID del producto", required = true, example = "1")
            @PathVariable Long productoId,

            @Parameter(description = "Archivo de imagen (JPG, PNG, WEBP)", required = true)
            @RequestPart("file") MultipartFile file) {

        ImagenResponse response = imagenService.subirImagen(productoId, file);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @GetMapping("/{productoId}")
    public ResponseEntity<List<ImagenResponse>> listarImagenesPorProducto(@PathVariable Long productoId) {
        List<ImagenResponse> imagenes = imagenService.listarImagenesPorProducto(productoId);
        return ResponseEntity.ok(imagenes);
    }

    @GetMapping("/{productoId}/principal")
    public ResponseEntity<ImagenResponse> buscarImagenPrincipal(@PathVariable Long productoId) {
        ImagenResponse imagen = imagenService.buscarPrincipalPorProductoId(productoId);
        return ResponseEntity.ok(imagen);
    }

    @GetMapping("/imagen/{imagenId}")
    public ResponseEntity<ImagenResponse> buscarPorId(@PathVariable Long imagenId) {
        ImagenResponse imagen = imagenService.buscarPorId(imagenId);
        return ResponseEntity.ok(imagen);
    }

    @PutMapping("/{imagenId}/principal")
    public ResponseEntity<ImagenResponse> marcarComoPrincipal(@PathVariable Long imagenId) {
        ImagenResponse response = imagenService.marcarComoPrincipal(imagenId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/imagen/{imagenId}")
    public ResponseEntity<Void> eliminarImagen(@PathVariable Long imagenId) {
        imagenService.eliminarImagen(imagenId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{productoId}")
    public ResponseEntity<Void> eliminarImagenesPorProducto(@PathVariable Long productoId) {
        imagenService.eliminarImagenesPorProducto(productoId);
        return ResponseEntity.noContent().build();
    }
}
