package com.devsteve.backend.services.storage;

import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface ICloudinaryService {
    Map<String, Object> uploadImage(MultipartFile file, String folder);
    void deleteImage(String publicId);
}