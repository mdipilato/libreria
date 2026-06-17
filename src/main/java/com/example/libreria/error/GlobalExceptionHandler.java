package com.example.libreria.error;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RisorsaNonTrovataException.class)
    public ErroreResponse gestisciNotFound(RisorsaNonTrovataException ex) {
        return new ErroreResponse(ex.getMessage());
    }

    @ExceptionHandler(ErroreValidazioneException.class)
    public ErroreResponse gestisciValidazione(ErroreValidazioneException ex) {
        return new ErroreResponse(ex.getMessage());
    }
}