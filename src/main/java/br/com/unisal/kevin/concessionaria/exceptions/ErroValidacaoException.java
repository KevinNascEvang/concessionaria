package br.com.unisal.kevin.concessionaria.exceptions;

public class ErroValidacaoException extends RuntimeException {
    public ErroValidacaoException(String message) {
        super(message);
    }
}
