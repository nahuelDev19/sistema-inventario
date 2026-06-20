package com.tuempresa.sistema_inventario.errors;

public class ReglaNegocioException extends RuntimeException{
    public ReglaNegocioException(String message) {
        super(message);
    }
}
