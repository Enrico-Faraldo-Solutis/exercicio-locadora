package br.com.solutis.locadora.exception.locacao;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class LocacaoNaoEncontradaException extends RuntimeException {
    public LocacaoNaoEncontradaException(String message) {
        super(message);
    }
}
