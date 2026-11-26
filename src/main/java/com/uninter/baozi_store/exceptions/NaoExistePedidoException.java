package com.uninter.baozi_store.exceptions;

public class NaoExistePedidoException extends RuntimeException {
    public NaoExistePedidoException(String message) {
        super(message);
    }
}
