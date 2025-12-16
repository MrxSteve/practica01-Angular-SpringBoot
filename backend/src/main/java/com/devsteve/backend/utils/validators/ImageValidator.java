package com.devsteve.backend.utils.validators;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;

@Component
public class ImageValidator {
    private static final List<String> ALLOWED_CONTENT_TYPES = Arrays.asList(
            "image/jpeg",
            "image/jpg",
            "image/png",
            "image/webp"
    );

    private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList(
            "jpg", "jpeg", "png", "webp"
    );

    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024; // 5MB en bytes

    private static final int MAX_IMAGES_PER_PRODUCT = 5;

    /**
     * Valida que el archivo no este vacio
     */
    public void validateFileNotEmpty(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("El archivo esta vacio o no se ha proporcionado");
        }
    }

    /**
     * Valida el tipo de contenido del archivo
     */
    public void validateContentType(MultipartFile file) {
        String contentType = file.getContentType();

        if (contentType == null || !ALLOWED_CONTENT_TYPES.contains(contentType.toLowerCase())) {
            throw new RuntimeException(
                    "Tipo de archivo no permitido. Solo se aceptan: JPG, JPEG, PNG, WEBP. " +
                    "Tipo recibido: " + contentType
            );
        }
    }

    /**
     * Valida la extension del archivo
     */
    public void validateFileExtension(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();

        if (originalFilename == null || !originalFilename.contains(".")) {
            throw new RuntimeException("El archivo no tiene extensión válida");
        }

        String extension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1).toLowerCase();

        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new RuntimeException(
                    "Extensión de archivo no permitida. Solo se aceptan: " +
                    String.join(", ", ALLOWED_EXTENSIONS) + ". " +
                    "Extensión recibida: " + extension
            );
        }
    }

    /**
     * Valida el tamaño del archivo
     */
    public void validateFileSize(MultipartFile file) {
        long fileSize = file.getSize();

        if (fileSize > MAX_FILE_SIZE) {
            double fileSizeMB = fileSize / (1024.0 * 1024.0);
            throw new RuntimeException(
                    String.format("El archivo excede el tamaño máximo permitido de 5MB. " +
                    "Tamaño del archivo: %.2f MB", fileSizeMB)
            );
        }

        if (fileSize == 0) {
            throw new RuntimeException("El archivo tiene tamaño 0 bytes");
        }
    }

    /**
     * Valida el limite de imagenes por producto
     */
    public void validateImageLimit(long currentImageCount) {
        if (currentImageCount >= MAX_IMAGES_PER_PRODUCT) {
            throw new RuntimeException(
                    "El producto ya tiene el máximo de " + MAX_IMAGES_PER_PRODUCT +
                    " imágenes permitidas"
            );
        }
    }

    /**
     * Valida todas las reglas del archivo de imagen
     */
    public void validateImageFile(MultipartFile file) {
        validateFileNotEmpty(file);
        validateContentType(file);
        validateFileExtension(file);
        validateFileSize(file);
    }
}

