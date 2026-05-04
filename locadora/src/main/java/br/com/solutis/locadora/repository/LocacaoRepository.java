package br.com.solutis.locadora.repository;

import br.com.solutis.locadora.model.Filme;
import br.com.solutis.locadora.model.Locacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocacaoRepository extends JpaRepository<Locacao, Long> {

    Boolean existsByFilmeAndDevolvidoNot(Filme filme, Boolean devolvido);
}
