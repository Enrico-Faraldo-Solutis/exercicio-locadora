package br.com.solutis.locadora.service;

import br.com.solutis.locadora.dto.locacao.LocacaoRequestDto;
import br.com.solutis.locadora.dto.locacao.LocacaoResponseDto;
import br.com.solutis.locadora.exception.cliente.ClienteNaoEncontradoException;
import br.com.solutis.locadora.exception.filme.FilmeNaoEncontradoException;
import br.com.solutis.locadora.exception.locacao.FilmeJaAlugadoException;
import br.com.solutis.locadora.exception.locacao.FilmeJaDevolvidoException;
import br.com.solutis.locadora.exception.locacao.LocacaoNaoEncontradaException;
import br.com.solutis.locadora.mapper.LocacaoMapper;
import br.com.solutis.locadora.model.Cliente;
import br.com.solutis.locadora.model.Filme;
import br.com.solutis.locadora.model.Locacao;
import br.com.solutis.locadora.repository.ClienteRepository;
import br.com.solutis.locadora.repository.FilmeRepository;
import br.com.solutis.locadora.repository.LocacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LocacaoService {

    @Autowired
    LocacaoRepository locacaoRepository;

    @Autowired
    ClienteRepository clienteRepository;

    @Autowired
    FilmeRepository filmeRepository;

    public List<LocacaoResponseDto> listar(){
        return LocacaoMapper.toResponse(locacaoRepository.findAll());
    }

    public LocacaoResponseDto alugar(LocacaoRequestDto request){
        Optional<Cliente> clienteOptional = clienteRepository.findById(request.getClienteId());

        if (clienteOptional.isEmpty()){
            throw new ClienteNaoEncontradoException("Cliente não foi encontrado");
        }

        Optional<Filme> filmeOptional = filmeRepository.findById(request.getFilmeId());

        if (filmeOptional.isEmpty()){
            throw new FilmeNaoEncontradoException("Filme não foi encontrado");
        }

        Cliente cliente = clienteOptional.get();
        Filme filme = filmeOptional.get();

        Boolean filmeJaAlugado = locacaoRepository
                .existsByFilmeAndDevolvidoNot(filme, true);

        if (filmeJaAlugado){
            throw new FilmeJaAlugadoException("Filme ainda não foi devolvido");
        }

        Locacao locacao = LocacaoMapper.toEntity(cliente, filme);

        return LocacaoMapper.toResponse(locacaoRepository.save(locacao));
    }

    public LocacaoResponseDto devolver(Long id){
        Optional<Locacao> locacaoOptional = locacaoRepository.findById(id);

        if (locacaoOptional.isEmpty()){
            throw new LocacaoNaoEncontradaException("Locação não encontrada");
        }

        Locacao locacao = locacaoOptional.get();

        if (locacao.getDevolvido()){
            throw new FilmeJaDevolvidoException("Filme já foi devolvido");
        }

        locacao.setDevolvido(true);
        locacao.setDataDevolucao(LocalDate.now());

        return LocacaoMapper.toResponse(locacaoRepository.save(locacao));
    }
}
