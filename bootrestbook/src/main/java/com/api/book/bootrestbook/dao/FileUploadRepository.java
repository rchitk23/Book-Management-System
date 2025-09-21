package com.api.book.bootrestbook.dao;

import com.api.book.bootrestbook.entities.FileUpload;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileUploadRepository extends JpaRepository<FileUpload, Integer> {
}
