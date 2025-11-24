package br.com.gui.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import br.com.gui.domain.Produto;

@Repository
public interface IProdutoRepository extends MongoRepository<Produto, String>{
	Optional<Produto> findByNome(String nome);
}
