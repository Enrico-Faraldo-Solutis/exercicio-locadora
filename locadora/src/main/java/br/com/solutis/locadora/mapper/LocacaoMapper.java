package br.com.solutis.locadora.mapper;

import br.com.solutis.locadora.dto.locacao.LocacaoResponseDto;
import br.com.solutis.locadora.model.Cliente;
import br.com.solutis.locadora.model.Filme;
import br.com.solutis.locadora.model.Locacao;

import java.time.LocalDate;
import java.util.List;

public class LocacaoMapper {

    public static Locacao toEntity(Cliente cliente, Filme filme){
        Locacao entity = new Locacao();

        entity.setDevolvido(false);
        entity.setDataLocacao(LocalDate.now());
        entity.setCliente(cliente);
        entity.setFilme(filme);

        return entity;
    }

    public static LocacaoResponseDto toResponse(Locacao entity){
        LocacaoResponseDto response = new LocacaoResponseDto();

        response.setId(entity.getId());
        response.setDevolvido(entity.getDevolvido());
        response.setDataLocacao(entity.getDataLocacao());
        response.setDataDevolucao(entity.getDataDevolucao());

        response.setCliente(ClienteMapper.toResponse(entity.getCliente()));

        response.setFilme(FilmeMapper.toResponse(entity.getFilme()));

        return response;
    }

    public static List<LocacaoResponseDto> toResponse(List<Locacao> entities){
        return entities.stream().map(LocacaoMapper::toResponse).toList();
    }
}
