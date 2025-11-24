package br.com.gui.usecase;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.gui.domain.Produto;
import br.com.gui.repository.IProdutoRepository;
import jakarta.validation.Valid;

@Service
public class CadastroProduto {
	private IProdutoRepository produtoRepository;
	
	@Autowired
	public CadastroProduto(IProdutoRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}
	
    public Produto cadastrar(@Valid Produto produto) {
        if (produto.getId() == null || produto.getId().isBlank()) {
        	produto.setId(UUID.randomUUID().toString());
        }
        return this.produtoRepository.save(produto);
    }

    public Produto atualizar(@Valid Produto produto) {
        return this.produtoRepository.save(produto);
    }

    public void remover(String id) {
        this.produtoRepository.deleteById(id);
    }
}
