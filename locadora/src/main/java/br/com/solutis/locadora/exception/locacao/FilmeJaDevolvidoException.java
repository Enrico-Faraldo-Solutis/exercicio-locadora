package br.com.solutis.locadora.exception.locacao;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.CONFLICT)
public class FilmeJaDevolvidoException extends RuntimeException {
    public FilmeJaDevolvidoException(String message) {
        super(message);
    }
}
