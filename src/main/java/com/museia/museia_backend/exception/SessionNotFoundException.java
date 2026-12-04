package com.museia.museia_backend.exception;

public class SessionNotFoundException extends RuntimeException {

    public SessionNotFoundException(String sessionId) {
        super("Session introuvable : " + sessionId);
    }
}
