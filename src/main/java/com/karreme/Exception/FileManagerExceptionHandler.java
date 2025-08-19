package com.karreme.Exception;

import com.karreme.Response.ResponseFile;
import com.karreme.Response.ResponseMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.io.FileNotFoundException;
import java.io.IOException;

@ControllerAdvice
public class FileManagerExceptionHandler {
    //control de error, cuando el archivo es muy grande

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<ResponseMessage> handleMaxSizeException(MaxUploadSizeExceededException exc) {
        return ResponseEntity
                .status(HttpStatus.EXPECTATION_FAILED)
                .body(new ResponseMessage("El archivo es mayor a 2MB"));
    }

    //control de error cuando el archivo no se encuetra

    @ExceptionHandler(FileNotFoundException.class)
    public ResponseEntity<ResponseMessage> handleFileNotFoundException(FileNotFoundException exc) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ResponseMessage("El archivo solicitado no fue encontrado"));
    }


    // control del error, cuando no se resuelve una peticcio (error interno del procesamiento del archivo )
    @ExceptionHandler(IOException.class)
    public  ResponseEntity<ResponseMessage> handelIOException (IOException exc){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage("hubo un error al procesar su peticcion "));
    }
}