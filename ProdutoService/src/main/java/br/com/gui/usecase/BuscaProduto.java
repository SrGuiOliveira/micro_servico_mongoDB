package br.com.gui.usecase;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import br.com.gui.domain.Produto;
import br.com.gui.exception.EntityNotFoundException;
import br.com.gui.repository.IProdutoRepository;

@Service
public class BuscaProduto {
	private IProdutoRepository produtoRepository;
	
	public BuscaProduto(IProdutoRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}
	public Page<Produto> buscar(Pageable pageable) {
		return produtoRepository.findAll(pageable);
	}
	
	public Produto buscarPorId(String id) {
		return produtoRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException(Produto.class, "id", id));
	}
	
	public Boolean isCadastrado(String id) {
		return produtoRepository.existsById(id);
	}

	public Produto buscarPorNome(String nome) {
		return produtoRepository.findByNome(nome)
				.orElseThrow(() -> new EntityNotFoundException(Produto.class, "nome", nome));
	}
}
