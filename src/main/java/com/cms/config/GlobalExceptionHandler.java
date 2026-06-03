package com.cms.config;


import com.cms.exception.FileInvalidExtensionException;
import com.cms.exception.FileNotFoundException;
import com.cms.exception.ResourceNotFoundException;
import com.cms.util.ResourceUtility;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.io.IOException;
import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
@Component
@AllArgsConstructor
public class GlobalExceptionHandler
{

    private final ResourceUtility resourceUtility;
    private final Logger logger= LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ResourceUtility> handleResourceNotFoundException(ResourceNotFoundException e)
    {
        logger.info("Fetching the user details {}",e.getMessage());
            resourceUtility.setMessage(e.getMessage());
            return ResponseEntity
                    .badRequest()
                    .body(resourceUtility);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e, Principal principal)
    {
        logger.warn("Validation failed for user {}",principal.getName());
        BindingResult bindingResult=e.getBindingResult();
        List<FieldError> error=bindingResult.getFieldErrors();

        Map<String,String> map=new HashMap<>();
        for(FieldError errors :error){
            map.put(errors.getField(),errors.getDefaultMessage());
            logger.error("Field {} - message: {}", errors.getField(), errors.getDefaultMessage());
        }
        return ResponseEntity
                .badRequest()
                .body(map);
    }

    // FileNotFoundException
    @ExceptionHandler(FileNotFoundException.class)
    public ResponseEntity<ResourceUtility> handleFileNotFoundException(FileNotFoundException e){
        resourceUtility.setMessage(e.getMessage());
        return ResponseEntity
                .badRequest()
                .body(resourceUtility);
    }

    // IOException
    @ExceptionHandler(IOException.class)
    public ResponseEntity<ResourceUtility> handleIOException(IOException e){
        resourceUtility.setMessage(e.getMessage());
        return ResponseEntity
                .badRequest()
                .body(resourceUtility);
    }

    //FileInvalidExtensionException
    @ExceptionHandler(FileInvalidExtensionException.class)
    public ResponseEntity<ResourceUtility> handleFileInvalidExtensionException(FileInvalidExtensionException e){
        resourceUtility.setMessage(e.getMessage());
        return ResponseEntity
                .badRequest()
                .body(resourceUtility);
    }

}
