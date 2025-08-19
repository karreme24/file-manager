package com.karreme.Service;

import com.karreme.Entity.FileEntity;
import com.karreme.Response.ResponseFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FileService {
    //permite almacenar o cargar archivos a la base de datos
    FileEntity store(MultipartFile file) throws IOException;
    //permite cargar archivos

    Optional<FileEntity> getFile(UUID id) throws FileNotFoundException;

    // permite consultar los archivos en bd

    List<ResponseFile> getAllFile();

}
