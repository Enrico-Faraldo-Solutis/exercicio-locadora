package br.com.solutis.locadora.service;

import br.com.solutis.locadora.dto.cliente.ClienteRequestDto;
import br.com.solutis.locadora.dto.cliente.ClienteResponseDto;
import br.com.solutis.locadora.mapper.ClienteMapper;
import br.com.solutis.locadora.model.Cliente;
import br.com.solutis.locadora.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<ClienteResponseDto> listar(){
        return ClienteMapper.toResponse(clienteRepository.findAll());
    }

    public ClienteResponseDto cadastrar(ClienteRequestDto request){
        Cliente entity = ClienteMapper.toEntity(request);

        entity = clienteRepository.save(entity);

        return ClienteMapper.toResponse(entity);
    }
}
