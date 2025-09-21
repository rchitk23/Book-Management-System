package com.api.book.bootrestbook.services;

import com.api.book.bootrestbook.dao.FileUploadRepository;
import com.api.book.bootrestbook.entities.FileUpload;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class FileUploadService {

    @Autowired
    private FileUploadRepository fileUploadRepository;

    public void saveFileUploadStatus(String fileName, boolean status) {
        FileUpload fileUpload = new FileUpload();
        fileUpload.setFileName(fileName);
        fileUpload.setUploadTime(LocalDateTime.now());
        fileUpload.setStatus(status);
        fileUploadRepository.save(fileUpload);
    }
}

