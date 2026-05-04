package br.com.solutis.locadora.controller;

import br.com.solutis.locadora.dto.filme.FilmeRequestDto;
import br.com.solutis.locadora.dto.filme.FilmeResponseDto;
import br.com.solutis.locadora.service.FilmeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    @Autowired
    FilmeService filmeService;

    @GetMapping
    public ResponseEntity<List<FilmeResponseDto>> listar(){
        List<FilmeResponseDto> response = filmeService.listar();

        if (response.isEmpty()){
            return ResponseEntity.status(204).build();
        }

        return ResponseEntity.status(200).body(response);
    }

    @PostMapping
    public ResponseEntity<FilmeResponseDto> cadastrar(
            @RequestBody @Valid FilmeRequestDto request){
        return ResponseEntity.status(201).body(filmeService.cadastrar(request));
    }
}
