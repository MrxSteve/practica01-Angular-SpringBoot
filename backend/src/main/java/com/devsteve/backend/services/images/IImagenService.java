package com.devsteve.backend.services.images;

import com.devsteve.backend.models.dto.response.ImagenResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IImagenService {
    ImagenResponse subirImagen(Long productoId, MultipartFile file);
    List<ImagenResponse> listarImagenesPorProducto(Long productoId);
    ImagenResponse marcarComoPrincipal(Long imagenId);
    void eliminarImagen(Long imagenId);
    void eliminarImagenesPorProducto(Long productoId);
    ImagenResponse buscarPorId(Long imagenId);
    ImagenResponse buscarPrincipalPorProductoId(Long productoId);
}
