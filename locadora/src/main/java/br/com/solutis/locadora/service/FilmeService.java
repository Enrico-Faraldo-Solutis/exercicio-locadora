package br.com.solutis.locadora.service;

import br.com.solutis.locadora.dto.filme.FilmeRequestDto;
import br.com.solutis.locadora.dto.filme.FilmeResponseDto;
import br.com.solutis.locadora.mapper.FilmeMapper;
import br.com.solutis.locadora.model.Filme;
import br.com.solutis.locadora.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmeService {

    @Autowired
    private FilmeRepository filmeRepository;

    public List<FilmeResponseDto> listar(){
        return FilmeMapper.toResponse(filmeRepository.findAll());
    }

    public FilmeResponseDto cadastrar(FilmeRequestDto request){
        Filme entity = FilmeMapper.toEntity(request);

        entity = filmeRepository.save(entity);

        return FilmeMapper.toResponse(entity);
    }
}
