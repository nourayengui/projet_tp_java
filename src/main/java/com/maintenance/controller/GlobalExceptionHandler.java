package com.maintenance.controller;

import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.maintenance.exception.BusinessRuleException;

/**
 * Transforme les erreurs métier en JSON {"message": "...", "error": "..."} lu par le front.
 * (demandes.js lit "message", intervention.js lit "error" : les deux sont fournis.)
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> badRequest(IllegalArgumentException e) {
        return reponse(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler({ HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class })
    public ResponseEntity<Map<String, String>> donneesInvalides(Exception e) {
        return reponse(HttpStatus.BAD_REQUEST, "Données invalides : vérifiez les champs du formulaire.");
    }

    @ExceptionHandler({ IllegalStateException.class, BusinessRuleException.class })
    public ResponseEntity<Map<String, String>> conflit(RuntimeException e) {
        return reponse(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(SecurityException.class)
    public ResponseEntity<Map<String, String>> interdit(SecurityException e) {
        return reponse(HttpStatus.FORBIDDEN, e.getMessage());
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Map<String, String>> introuvable(NoSuchElementException e) {
        return reponse(HttpStatus.NOT_FOUND, e.getMessage());
    }

    private ResponseEntity<Map<String, String>> reponse(HttpStatus s, String msg) {
        String texte = (msg == null) ? s.getReasonPhrase() : msg;
        return ResponseEntity.status(s).body(Map.of("message", texte, "error", texte));
    }
}
