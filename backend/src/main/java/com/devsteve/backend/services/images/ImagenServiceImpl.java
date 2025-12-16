package com.devsteve.backend.services.images;

import com.devsteve.backend.models.dto.response.ImagenResponse;
import com.devsteve.backend.models.entities.ImagenEntity;
import com.devsteve.backend.models.entities.ProductoEntity;
import com.devsteve.backend.repositories.ImagenRepository;
import com.devsteve.backend.repositories.ProductoRepository;
import com.devsteve.backend.services.storage.ICloudinaryService;
import com.devsteve.backend.utils.mappers.ImagenMapper;
import com.devsteve.backend.utils.validators.ImageValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ImagenServiceImpl implements IImagenService {
    private final ImagenRepository imagenRepository;
    private final ProductoRepository productoRepository;
    private final ICloudinaryService cloudinaryService;
    private final ImagenMapper imagenMapper;
    private final ImageValidator imageValidator;

    private static final String CLOUDINARY_FOLDER = "productos";

    @Override
    @Transactional
    public ImagenResponse subirImagen(Long productoId, MultipartFile file) {
        log.info("Iniciando subida de imagen para producto ID: {}", productoId);

        ProductoEntity producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new RuntimeException("No existe el producto con ID: " + productoId));

        imageValidator.validateImageFile(file);

        long imageCount = imagenRepository.countByProducto_Id(productoId);
        imageValidator.validateImageLimit(imageCount);

        Map<String, Object> uploadResult = cloudinaryService.uploadImage(file, CLOUDINARY_FOLDER);
        String imageUrl = (String) uploadResult.get("secure_url");
        String publicId = (String) uploadResult.get("public_id");

        log.info("Imagen subida a Cloudinary. URL: {}, Public ID: {}", imageUrl, publicId);

        ImagenEntity imagenEntity = ImagenEntity.builder()
                .url(imageUrl)
                .principal(imageCount == 0)
                .producto(producto)
                .build();

        ImagenEntity savedEntity = imagenRepository.save(imagenEntity);

        log.info("Imagen guardada en BD con ID: {}", savedEntity.getId());

        return imagenMapper.toResponse(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ImagenResponse> listarImagenesPorProducto(Long productoId) {
        log.info("Listando imágenes del producto ID: {}", productoId);

        if (!productoRepository.existsById(productoId)) {
            throw new RuntimeException("No existe el producto con ID: " + productoId);
        }

        List<ImagenEntity> imagenes = imagenRepository.findByProducto_Id(productoId);

        return imagenes.stream()
                .map(imagenMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ImagenResponse marcarComoPrincipal(Long imagenId) {
        log.info("Marcando imagen ID: {} como principal", imagenId);

        ImagenEntity imagen = imagenRepository.findById(imagenId)
                .orElseThrow(() -> new RuntimeException("No existe la imagen con ID: " + imagenId));

        Long productoId = imagen.getProducto().getId();
        List<ImagenEntity> imagenesDelProducto = imagenRepository.findByProducto_Id(productoId);

        imagenesDelProducto.forEach(img -> img.setPrincipal(false));
        imagenRepository.saveAll(imagenesDelProducto);

        imagen.setPrincipal(true);
        ImagenEntity updatedImagen = imagenRepository.save(imagen);

        log.info("Imagen ID: {} marcada como principal exitosamente", imagenId);

        return imagenMapper.toResponse(updatedImagen);
    }

    @Override
    @Transactional
    public void eliminarImagen(Long imagenId) {
        log.info("Eliminando imagen ID: {}", imagenId);

        ImagenEntity imagen = imagenRepository.findById(imagenId)
                .orElseThrow(() -> new RuntimeException("No existe la imagen con ID: " + imagenId));

        String imageUrl = imagen.getUrl();
        boolean eraPrincipal = imagen.getPrincipal();
        Long productoId = imagen.getProducto().getId();

        String publicId = extractPublicIdFromUrl(imageUrl);

        if (publicId != null) {
            try {
                cloudinaryService.deleteImage(publicId);
                log.info("Imagen eliminada de Cloudinary: {}", publicId);
            } catch (Exception e) {
                log.warn("No se pudo eliminar la imagen de Cloudinary: {}. Continuando con eliminación de BD.", publicId);
            }
        }

        imagenRepository.delete(imagen);
        log.info("Imagen ID: {} eliminada exitosamente de BD", imagenId);

        if (eraPrincipal) {
            List<ImagenEntity> imagenesRestantes = imagenRepository.findByProducto_Id(productoId);
            if (!imagenesRestantes.isEmpty()) {
                ImagenEntity nuevaPrincipal = imagenesRestantes.get(0);
                nuevaPrincipal.setPrincipal(true);
                imagenRepository.save(nuevaPrincipal);
                log.info("Nueva imagen principal asignada: ID {}", nuevaPrincipal.getId());
            }
        }
    }

    @Override
    @Transactional
    public void eliminarImagenesPorProducto(Long productoId) {
        log.info("Eliminando todas las imágenes del producto ID: {}", productoId);

        if (!productoRepository.existsById(productoId)) {
            throw new RuntimeException("No existe el producto con ID: " + productoId);
        }

        List<ImagenEntity> imagenes = imagenRepository.findByProducto_Id(productoId);

        if (imagenes.isEmpty()) {
            log.info("No hay imágenes para eliminar del producto ID: {}", productoId);
            return;
        }

        for (ImagenEntity imagen : imagenes) {
            String publicId = extractPublicIdFromUrl(imagen.getUrl());
            if (publicId != null) {
                try {
                    cloudinaryService.deleteImage(publicId);
                    log.info("Imagen eliminada de Cloudinary: {}", publicId);
                } catch (Exception e) {
                    log.warn("No se pudo eliminar la imagen de Cloudinary: {}. Continuando...", publicId);
                }
            }
        }

        imagenRepository.deleteAllByProducto_Id(productoId);
        log.info("Todas las imágenes del producto ID: {} eliminadas exitosamente", productoId);
    }

    @Override
    @Transactional(readOnly = true)
    public ImagenResponse buscarPorId(Long imagenId) {
        log.info("Buscando imagen ID: {}", imagenId);

        ImagenEntity imagen = imagenRepository.findById(imagenId)
                .orElseThrow(() -> new RuntimeException("No existe la imagen con ID: " + imagenId));

        return imagenMapper.toResponse(imagen);
    }

    @Override
    @Transactional(readOnly = true)
    public ImagenResponse buscarPrincipalPorProductoId(Long productoId) {
        log.info("Buscando imagen principal del producto ID: {}", productoId);

        if (!productoRepository.existsById(productoId)) {
            throw new RuntimeException("No existe el producto con ID: " + productoId);
        }

        ImagenEntity imagenPrincipal = imagenRepository.findByProducto_IdAndPrincipalTrue(productoId)
                .orElseThrow(() -> new RuntimeException("El producto ID: " + productoId + " no tiene imagen principal"));

        return imagenMapper.toResponse(imagenPrincipal);
    }

    /**
     * Extrae el public_id de una URL de Cloudinary
     * @param imageUrl URL completa de Cloudinary
     * @return public_id extraído
     */
    private String extractPublicIdFromUrl(String imageUrl) {
        try {
            // URL: https://res.cloudinary.com/cloud/image/upload/v1234567890/productos/imagen123.jpg
            // Se extrae: productos/imagen123

            if (imageUrl == null || !imageUrl.contains("/upload/")) {
                log.warn("URL de imagen no válida para extraer public_id: {}", imageUrl);
                return null;
            }

            String[] parts = imageUrl.split("/upload/");
            if (parts.length < 2) {
                return null;
            }

            // Tomar la parte despues de /upload/
            String afterUpload = parts[1];

            // Remover la version (v1234567890/)
            String withoutVersion = afterUpload.substring(afterUpload.indexOf("/") + 1);

            // Remover la extension (.jpg, .png, etc.)
            int lastDotIndex = withoutVersion.lastIndexOf(".");
            if (lastDotIndex > 0) {
                withoutVersion = withoutVersion.substring(0, lastDotIndex);
            }

            return withoutVersion;

        } catch (Exception e) {
            log.error("Error al extraer public_id de la URL: {}", imageUrl, e);
            return null;
        }
    }
}
