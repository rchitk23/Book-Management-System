package com.api.book.bootrestbook.controllers;

import com.api.book.bootrestbook.helper.FileUploadHelper;
import com.api.book.bootrestbook.services.FileUploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@RestController
public class FileUploadController {

    @Autowired
    private FileUploadHelper fileUploadHelper;

    @Autowired
    private FileUploadService fileUploadService;

    @PostMapping("/upload-file")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            // Validation
            if (file.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Request must contain a file");
            }

            if (!file.getContentType().equals("image/jpeg")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Only JPEG content type is allowed");
            }

            // File upload
            boolean isUploaded = fileUploadHelper.uploadFile(file);
            fileUploadService.saveFileUploadStatus(file.getOriginalFilename(), isUploaded);
            if (isUploaded) {
                return ResponseEntity.ok("File is successfully uploaded");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong! Try again");
    }


    @PostMapping("/upload-from-url")
    public ResponseEntity<String> uploadFromUrl(@RequestParam("url") String url) {
        try {
            java.net.URL imageUrl = new java.net.URL(url);

            // Extract original file name
            String originalFileName = Paths.get(imageUrl.getPath()).getFileName().toString();

            // Sanitize (replace illegal characters with "_")
            String safeFileName = originalFileName.replaceAll("[^a-zA-Z0-9\\.\\-]", "_");

            // Target folder
            File directory = new File("C:\\Users\\rachi\\OneDrive\\Desktop\\boot\\bootrestbook\\src\\main\\resources\\static\\image\\");
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // Final file path
            File targetFile = new File(directory, safeFileName);

            // Save the file
            try (var in = imageUrl.openStream()) {
                Files.copy(in, targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }

            fileUploadService.saveFileUploadStatus(safeFileName, true);
            return ResponseEntity.ok("File downloaded and uploaded successfully: " + safeFileName);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to upload from URL");
        }
    }



}