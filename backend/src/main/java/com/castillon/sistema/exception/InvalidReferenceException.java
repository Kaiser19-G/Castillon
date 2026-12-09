package com.castillon.sistema.exception;

public class InvalidReferenceException extends RuntimeException {

    public InvalidReferenceException(String resource, Object id) {
        super("El registro referenciado " + resource + " con id " + id + " no existe");
    }
}
