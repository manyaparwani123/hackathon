package com.apnakhayaal.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Set;
import java.util.UUID;

@Service
public class MedicalReportStorageService {

    @Value("${carenest.upload-dir:./carenest-uploads/medical-reports}")
    private String uploadDirectory;

    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024;

    private static final Set<String> ALLOWED_TYPES = Set.of(
            "application/pdf",
            "image/jpeg",
            "image/png"
    );

    public String storeFile(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException(
                    "Please select a file to upload");
        }

        if (file.getSize() > MAX_FILE_SIZE) {
            throw new IllegalArgumentException(
                    "File size must not exceed 10 MB");
        }

        String contentType = file.getContentType();

        if (contentType == null ||
                !ALLOWED_TYPES.contains(contentType.toLowerCase())) {

            throw new IllegalArgumentException(
                    "Only PDF, JPG and PNG files are allowed");
        }

        String originalName = file.getOriginalFilename();

        if (originalName == null || originalName.isBlank()) {
            throw new IllegalArgumentException(
                    "Invalid file name");
        }

        String extension;

        switch (contentType.toLowerCase()) {
            case "application/pdf" -> extension = ".pdf";
            case "image/jpeg" -> extension = ".jpg";
            case "image/png" -> extension = ".png";
            default -> throw new IllegalArgumentException(
                    "Unsupported file type");
        }

        String storedFileName = UUID.randomUUID() + extension;

        Path directory = Paths.get(uploadDirectory)
                .toAbsolutePath()
                .normalize();

        Files.createDirectories(directory);

        Path destination = directory.resolve(storedFileName)
                .normalize();

        if (!destination.startsWith(directory)) {
            throw new IOException("Invalid file destination");
        }

        file.transferTo(destination);

        return destination.toString();
    }
    public void deleteStoredFile(String filePath) throws IOException {

        Path path = Paths.get(filePath)
                .toAbsolutePath()
                .normalize();

        Path directory = Paths.get(uploadDirectory)
                .toAbsolutePath()
                .normalize();

        if (!path.startsWith(directory)) {
            throw new IOException("Invalid file path");
        }

        Files.deleteIfExists(path);
    }
}
