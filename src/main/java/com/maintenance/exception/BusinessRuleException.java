package com.maintenance.exception;

/**
 * Violation d'une règle de gestion (conflit, statut non autorisé...).
 * Le message nomme la règle violée ; il est renvoyé au front par GlobalExceptionHandler.
 */
public class BusinessRuleException extends RuntimeException {

    public BusinessRuleException(String message) {
        super(message);
    }
}
