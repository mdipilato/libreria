package com.example.libreria.error;

public class ErroreResponse {

    private String messaggio;

    public ErroreResponse(String messaggio) {
        this.messaggio = messaggio;
    }

    public String getMessaggio() {
        return messaggio;
    }
}