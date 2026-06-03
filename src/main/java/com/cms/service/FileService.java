package com.cms.service;

import com.cms.model.Officer;
import com.cms.repository.OfficerRepository;
import com.cms.util.FileUtility;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
@AllArgsConstructor
public class FileService {

    private final OfficerService officerService;
    private final OfficerRepository officerRepository;

    private static final String UPLOAD_LOC="D:/Uploads";

    public void upload(String username, MultipartFile file) throws IOException {
        Officer officer=officerService.getByUsername(username);
        // this officer coming from DB does not have the ID path attached to it

        //Validate file
        FileUtility.validateFile(file);

        // Original filename
        String filename=file.getOriginalFilename();

        // i am creating the path where i will upload the file: destination
        Path uploadPath=Paths.get(UPLOAD_LOC);

        // Attach the file name to the upload path
        Path destinationpath=uploadPath.resolve(filename);

        // Copy the original file (Multipart) on to destination upload path
        Files.copy(file.getInputStream(),destinationpath, StandardCopyOption.REPLACE_EXISTING);

        officer.setIdPath(filename);

        officerRepository.save(officer);
    }
}
