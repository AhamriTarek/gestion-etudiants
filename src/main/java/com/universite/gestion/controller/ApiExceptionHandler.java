package com.universite.gestion.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    // Donnée invalide : 400 avec le message de la première contrainte non respectée
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> donneeInvalide(MethodArgumentNotValidException exception) {
        return Map.of("message", exception.getBindingResult().getAllErrors().get(0).getDefaultMessage());
    }

    // Email déjà enregistré : 409
    @ExceptionHandler(EmailDejaUtiliseException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> emailDejaUtilise(EmailDejaUtiliseException exception) {
        return Map.of("message", "Cet email est déjà utilisé");
    }
}
