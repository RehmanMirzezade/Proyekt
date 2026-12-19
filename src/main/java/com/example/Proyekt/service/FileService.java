package com.example.Proyekt.service;

import com.example.Proyekt.dto.FileUploadResponseDto;
import com.example.Proyekt.exception.ResourceNotFoundException;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class FileService {

    private final Path uploadDir = Paths.get("uploads").toAbsolutePath().normalize();

    public FileUploadResponseDto uploadFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Fayl boş ola bilməz");
        }

        try {
            Files.createDirectories(uploadDir);

            String originalFilename = file.getOriginalFilename();
            String extension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }

            String uuidName = UUID.randomUUID() + extension;
            Path target = uploadDir.resolve(uuidName).normalize();
            if (!target.startsWith(uploadDir)) {
                throw new IllegalArgumentException("Yanlış fayl yolu");
            }

            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
            return FileUploadResponseDto.builder()
                    .uuidName(uuidName)
                    .build();
        } catch (IOException e) {
            throw new RuntimeException("Fayl yüklənərkən xəta baş verdi", e);
        }
    }

    public Resource loadFileAsResource(String filename) {
        try {
            Path target = uploadDir.resolve(filename).normalize();
            if (!target.startsWith(uploadDir) || !Files.exists(target)) {
                throw new ResourceNotFoundException("Fayl tapılmadı: " + filename);
            }

            Resource resource = new UrlResource(target.toUri());
            if (!resource.exists() || !resource.isReadable()) {
                throw new ResourceNotFoundException("Fayl oxuna bilmədi: " + filename);
            }
            return resource;
        } catch (MalformedURLException e) {
            throw new ResourceNotFoundException("Fayl tapılmadı: " + filename);
        }
    }
}