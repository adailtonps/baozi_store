package com.uninter.baozi_store.exceptions;

public class NaoExisteProdutoException extends RuntimeException {
    public NaoExisteProdutoException(String message) {
        super(message);
    }
}
