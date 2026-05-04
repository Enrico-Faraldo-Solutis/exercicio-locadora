package br.com.solutis.locadora.controller;

import br.com.solutis.locadora.dto.locacao.LocacaoRequestDto;
import br.com.solutis.locadora.dto.locacao.LocacaoResponseDto;
import br.com.solutis.locadora.service.LocacaoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locacoes")
public class LocacaoController {

    @Autowired
    LocacaoService locacaoService;

    @GetMapping
    public ResponseEntity<List<LocacaoResponseDto>> listar(){
        List<LocacaoResponseDto> response = locacaoService.listar();

        if (response.isEmpty()){
            return ResponseEntity.status(204).build();
        }

        return ResponseEntity.status(200).body(response);
    }

    @PostMapping
    public ResponseEntity<LocacaoResponseDto> alugar(
            @RequestBody @Valid LocacaoRequestDto request){
        return ResponseEntity.status(201).body(locacaoService.alugar(request));
    }

    @PutMapping("/{id}/devolucao")
    public ResponseEntity<LocacaoResponseDto> devolver(
            @PathVariable Long id
    ){
        return ResponseEntity.status(200).body(locacaoService.devolver(id));
    }
}
