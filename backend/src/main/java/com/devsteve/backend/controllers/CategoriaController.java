package com.devsteve.backend.controllers;

import com.devsteve.backend.models.dto.request.CategoriaRequest;
import com.devsteve.backend.models.dto.response.CategoriaResponse;
import com.devsteve.backend.services.catalogo.ICategoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor
public class CategoriaController {
    private final ICategoriaService categoriaService;

    @PostMapping
    public ResponseEntity<CategoriaResponse> crear(@RequestBody @Valid CategoriaRequest request) {
        CategoriaResponse response = categoriaService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaResponse> actualizar(@PathVariable Long id, @RequestBody @Valid CategoriaRequest request) {
        CategoriaResponse response = categoriaService.actualizar(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<CategoriaResponse>> buscarPorId(@PathVariable Long id) {
        Optional<CategoriaResponse> response = categoriaService.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<CategoriaResponse>> listarTodos(Pageable pageable) {
        Page<CategoriaResponse> categorias = categoriaService.listarTodos(pageable);
        return ResponseEntity.ok(categorias);
    }

    @GetMapping("/nombre")
    public ResponseEntity<Optional<CategoriaResponse>> buscarPorNombre(@RequestParam String nombre) {
        Optional<CategoriaResponse> response = categoriaService.buscarPorNombre(nombre);
        return  ResponseEntity.ok(response);
    }
}
