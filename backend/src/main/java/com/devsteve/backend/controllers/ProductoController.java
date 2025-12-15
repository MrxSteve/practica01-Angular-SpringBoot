package com.devsteve.backend.controllers;

import com.devsteve.backend.models.dto.request.ProductoRequest;
import com.devsteve.backend.models.dto.request.update.UpdateProducto;
import com.devsteve.backend.models.dto.response.ProductoResponse;
import com.devsteve.backend.services.catalogo.IProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {
    private final IProductoService productoService;

    @PostMapping
    public ResponseEntity<ProductoResponse> crear(@RequestBody @Valid ProductoRequest request) {
        ProductoResponse response = productoService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponse> actualizar(@PathVariable Long id, @RequestBody @Valid UpdateProducto request) {
        ProductoResponse response = productoService.actualizar(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<ProductoResponse>> buscarPorId(@PathVariable Long id) {
        Optional<ProductoResponse> response = productoService.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<ProductoResponse>> listarTodos(Pageable pageable) {
        Page<ProductoResponse> productos = productoService.listarTodos(pageable);
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/nombre")
    public ResponseEntity<Page<ProductoResponse>> buscarPorNombre(@RequestParam String nombre, Pageable pageable) {
        Page<ProductoResponse> response = productoService.buscarPorNombre(nombre, pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/categoria/{categoriaId}")
    public ResponseEntity<Page<ProductoResponse>> buscarPorCategoria(@PathVariable Long categoriaId, Pageable pageable) {
        Page<ProductoResponse> response = productoService.buscarPorCategoria(categoriaId, pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/estado")
    public ResponseEntity<Page<ProductoResponse>> buscarPorEstado(@RequestParam Boolean estado, Pageable pageable) {
        Page<ProductoResponse> response = productoService.buscarPorEstado(estado, pageable);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<ProductoResponse> cambiarEstado(@PathVariable Long id, @RequestParam Boolean nuevoEstado) {
        ProductoResponse response = productoService.cambiarEstado(id, nuevoEstado);
        return ResponseEntity.ok(response);
    }
}
