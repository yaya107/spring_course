package org.formation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ControllerExceptionHandler {

    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    Map<String, String> handleValidationExceptions(MethodArgumentNotValidException e) {
        return e.getBindingResult().getFieldErrors().stream()
                .collect(
                        Collectors.toMap(
                                FieldError::getField,
                                FieldError::getDefaultMessage
                        )
                );


    }



//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ProblemDetail handleValidationExceptions(MethodArgumentNotValidException e) {
//        // 1. Création de l'objet ProblemDetail avec le statut HTTP
//        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
//                HttpStatus.BAD_REQUEST,
//                "Erreur de validation des données"
//        );
//        problemDetail.setTitle("Requête invalide");
//
//        // 2. Récupération des erreurs (identique à votre ancien code)
//        Map<String, String> errors = e.getBindingResult().getFieldErrors().stream()
//                .collect(Collectors.toMap(
//                        FieldError::getField,
//                        FieldError::getDefaultMessage,
//                        (msg1, msg2) -> msg1 // Gère les cas où un champ a plusieurs erreurs
//                ));
//
//        // 3. Ajout des erreurs dans une propriété personnalisée "errors"
//        problemDetail.setProperty("errors", errors);
//
//        return problemDetail;
//    }


//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    ProblemDetail handleValidationExceptions(MethodArgumentNotValidException e) {
//        ProblemDetail pd = e.getBody(); // Récupère le ProblemDetail natif de Spring (Titre, Statut 400 déjà prêts)
//
//        Map<String, String> errors = new HashMap<>();
//        e.getFieldErrors().forEach(err -> errors.putIfAbsent(err.getField(), err.getDefaultMessage()));
//
//        pd.setProperty("errors", errors);
//        return pd;
//    }
}
