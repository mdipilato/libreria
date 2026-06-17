package com.example.libreria.error;

public class ErroreValidazioneException extends RuntimeException {
    public ErroreValidazioneException(String messaggio) {
        super(messaggio);
    }
}