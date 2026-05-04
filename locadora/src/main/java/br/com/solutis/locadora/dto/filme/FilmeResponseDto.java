package br.com.solutis.locadora.dto.filme;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FilmeResponseDto {

    private Long id;

    private String titulo;

    private String genero;

    private String diretor;
}
