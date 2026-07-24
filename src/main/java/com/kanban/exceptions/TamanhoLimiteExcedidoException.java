package com.kanban.exceptions;

public class TamanhoLimiteExcedidoException extends RuntimeException {
    public TamanhoLimiteExcedidoException(String message) {
        super(message);
    }
}
