package br.com.solutis.locadora.mapper;

import br.com.solutis.locadora.dto.filme.FilmeRequestDto;
import br.com.solutis.locadora.dto.filme.FilmeResponseDto;
import br.com.solutis.locadora.model.Filme;

import java.util.List;

public class FilmeMapper {

    public static Filme toEntity(FilmeRequestDto request){
        Filme filme = new Filme();

        filme.setDiretor(request.getDiretor());
        filme.setGenero(request.getGenero());
        filme.setTitulo(request.getTitulo());

        return filme;
    }

    public static FilmeResponseDto toResponse(Filme entity){
        FilmeResponseDto response = new FilmeResponseDto();

        response.setId(entity.getId());
        response.setDiretor(entity.getDiretor());
        response.setGenero(entity.getGenero());
        response.setTitulo(entity.getTitulo());

        return response;
    }

    public static List<FilmeResponseDto> toResponse(List<Filme> entities){

        return entities.stream().map(FilmeMapper::toResponse).toList();
    }
}
