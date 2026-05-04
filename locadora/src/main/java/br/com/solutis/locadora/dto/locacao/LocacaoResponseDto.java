package br.com.solutis.locadora.dto.locacao;

import br.com.solutis.locadora.dto.cliente.ClienteResponseDto;
import br.com.solutis.locadora.dto.filme.FilmeResponseDto;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class LocacaoResponseDto {

    private Long id;

    private LocalDate dataLocacao;

    private LocalDate dataDevolucao;

    private boolean devolvido;

    private ClienteResponseDto cliente;

    private FilmeResponseDto filme;
}
