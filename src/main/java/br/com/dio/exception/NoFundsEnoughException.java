package br.com.dio.exception;

public class NoFoundsEnoughtException extends RuntimeException {
    public NoFoundsEnoughtException(String message) {
        super(message);
    }
}
