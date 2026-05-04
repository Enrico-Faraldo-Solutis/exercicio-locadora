package br.com.solutis.locadora.controller;

import br.com.solutis.locadora.dto.cliente.ClienteRequestDto;
import br.com.solutis.locadora.dto.cliente.ClienteResponseDto;
import br.com.solutis.locadora.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public ResponseEntity<List<ClienteResponseDto>> listar(){
        List<ClienteResponseDto> response = clienteService.listar();

        if (response.isEmpty()){
            return ResponseEntity.status(204).build();
        }

        return ResponseEntity.status(200).body(response);
    }

    @PostMapping
    public ResponseEntity<ClienteResponseDto> cadastrar(
            @RequestBody @Valid ClienteRequestDto request){
        return ResponseEntity.status(201).body(clienteService.cadastrar(request));
    }
}
