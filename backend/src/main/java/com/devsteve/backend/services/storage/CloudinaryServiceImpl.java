package com.devsteve.backend.services.storage;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class CloudinaryServiceImpl implements ICloudinaryService {
    private final Cloudinary cloudinary;

    @Override
    public Map<String, Object> uploadImage(MultipartFile file, String folder) {
        try {
            log.info("Subiendo imagen a Cloudinary. Folder: {}, Filename: {}", folder, file.getOriginalFilename());

            Map<String, Object> uploadResult = cloudinary.uploader().upload(
                    file.getBytes(),
                    ObjectUtils.asMap(
                            "folder", folder,
                            "resource_type", "image"
                    )
            );

            log.info("Imagen subida exitosamente. Public ID: {}", uploadResult.get("public_id"));
            return uploadResult;

        } catch (IOException e) {
            log.error("Error al subir imagen a Cloudinary: {}", e.getMessage(), e);
            throw new RuntimeException("Error al subir la imagen: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteImage(String publicId) {
        try {
            log.info("Eliminando imagen de Cloudinary. Public ID: {}", publicId);

            Map<String, Object> deleteResult = cloudinary.uploader().destroy(
                    publicId,
                    ObjectUtils.emptyMap()
            );

            String result = (String) deleteResult.get("result");

            if ("ok".equals(result)) {
                log.info("Imagen eliminada exitosamente de Cloudinary");
            } else if ("not found".equals(result)) {
                log.warn("La imagen no fue encontrada en Cloudinary: {}", publicId);
            } else {
                log.warn("Resultado inesperado al eliminar imagen: {}", result);
            }

        } catch (IOException e) {
            log.error("Error al eliminar imagen de Cloudinary: {}", e.getMessage(), e);
            throw new RuntimeException("Error al eliminar la imagen: " + e.getMessage(), e);
        }
    }
}
