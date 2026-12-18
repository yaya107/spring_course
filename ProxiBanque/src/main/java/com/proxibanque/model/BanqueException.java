package com.proxibanque.model;

/** Erreur métier (règle de gestion violée). */
public class BanqueException extends RuntimeException {
    public BanqueException(String message) { super(message); }
}
