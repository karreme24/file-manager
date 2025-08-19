package com.karreme.Service;


import ch.qos.logback.core.util.StringUtil;
import com.karreme.Entity.FileEntity;
import com.karreme.Repository.FileRepository;
import com.karreme.Response.ResponseFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FileServiceImpl implements FileService {

    @Autowired
    private FileRepository fileRepository;

    @Override
    public FileEntity store(MultipartFile file) throws IOException {
        String filename = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
        FileEntity fileEntity = FileEntity.builder()
                .name(filename)
                .type(file.getContentType())
                .data(file.getBytes())
                .build();

        return fileRepository.save(fileEntity);
    }

    @Override
    public Optional<FileEntity> getFile(UUID id) throws FileNotFoundException {
        Optional<FileEntity> file =fileRepository.findById(id);
        if (file.isPresent()){
            return file;
        }
        throw new FileNotFoundException();
    }

    @Override
    public List<ResponseFile> getAllFile() {
        List<ResponseFile> files = fileRepository.findAll().stream().map(dbfile ->{
            String fileDowloadUri = ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("api/fileManager/files/")
                    .path(dbfile.getId().toString())
                    .toUriString();

            return ResponseFile.builder()
                    .name(dbfile.getName())
                    .url(fileDowloadUri)
                    .type(dbfile.getType())
                    .size(dbfile.getData().length).build();


        }).collect(Collectors.toList());
        return files;
    }
}
