package br.com.solutis.locadora.dto.cliente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClienteRequestDto {

    @NotBlank
    private String nome;

    @NotBlank
    @Email
    private String email;
}
