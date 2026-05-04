package br.com.solutis.locadora.dto.locacao;

import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LocacaoRequestDto {

    @Positive
    private Long clienteId;

    @Positive
    private Long filmeId;
}
