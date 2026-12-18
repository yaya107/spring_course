package com.proxibanque.web;

import com.proxibanque.model.BanqueException;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
class ApiExceptionHandler {
    /** Règle métier violée : 404 si l'objet est introuvable, 400 sinon. */
    @ExceptionHandler(BanqueException.class)
    ResponseEntity<Map<String, String>> metier(BanqueException e) {
        HttpStatus s = e.getMessage().contains("introuvable") ? HttpStatus.NOT_FOUND : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(s).body(Map.of("message", e.getMessage()));
    }
}
