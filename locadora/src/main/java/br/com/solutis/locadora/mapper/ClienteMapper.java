package br.com.solutis.locadora.mapper;

import br.com.solutis.locadora.dto.cliente.ClienteRequestDto;
import br.com.solutis.locadora.dto.cliente.ClienteResponseDto;
import br.com.solutis.locadora.model.Cliente;

import java.util.List;

public class ClienteMapper {

    public static Cliente toEntity(ClienteRequestDto request){
        Cliente cliente = new Cliente();

        cliente.setEmail(request.getEmail());
        cliente.setNome(request.getNome());

        return cliente;
    }

    public static ClienteResponseDto toResponse(Cliente entity){
        ClienteResponseDto response = new ClienteResponseDto();

        response.setId(entity.getId());
        response.setEmail(entity.getEmail());
        response.setNome(entity.getNome());

        return response;
    }

    public static List<ClienteResponseDto> toResponse(List<Cliente> entities){

        return entities.stream().map(ClienteMapper::toResponse).toList();
    }
}
