package com.cms.util;


import com.cms.exception.FileInvalidExtensionException;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.util.List;

public class FileUtility {

    public static void validateFile(MultipartFile File) throws FileNotFoundException {

        if(File.isEmpty()){
            throw  new FileNotFoundException("Please select the file to upload..");
        }

        List<String> allowedExts=List.of("png","jpeg","jpg","pdf");
        // Exact the extension of uploaded file
        String filename=File.getOriginalFilename();//pan.jpeg

        String ext=filename.split("\\.")[1];

        if(!allowedExts.contains(ext))
            throw new FileInvalidExtensionException(ext + " not allowed");



    }
}
