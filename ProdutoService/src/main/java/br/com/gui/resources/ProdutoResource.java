package br.com.gui.resources;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.gui.domain.Produto;
import br.com.gui.usecase.BuscaProduto;
import br.com.gui.usecase.CadastroProduto;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/produto")
public class ProdutoResource {
	private BuscaProduto buscaProduto;
	private CadastroProduto cadastroProduto;
	
	@Autowired
	public ProdutoResource(BuscaProduto buscaProduto, CadastroProduto cadastroProduto) {
		this.buscaProduto = buscaProduto;
		this.cadastroProduto = cadastroProduto;
	}
	
	@GetMapping
	@Operation(summary = "Busca todos os produtos")
	public ResponseEntity<Page<Produto>> buscar(Pageable pageable) {
		return ResponseEntity.ok(buscaProduto.buscar(pageable));
	}
	
	@GetMapping(value = "/{id}")
	@Operation(summary = "Busca um produto pelo id")
	public ResponseEntity<Produto> buscarPorId(String id) {
		return ResponseEntity.ok(buscaProduto.buscarPorId(id));
	}
	
	@GetMapping(value = "isCadastrado/{id}")
	@Operation(summary = "Verifica se o produto está cadastrado")
	public ResponseEntity<Boolean> isCadastrado(String id) {
		return ResponseEntity.ok(buscaProduto.isCadastrado(id));
	}
	
	@PostMapping
	@Operation(summary = "Cadastra um produto")
	public ResponseEntity<Produto> cadastrar(@RequestBody @Valid Produto produto) {
		return ResponseEntity.ok(cadastroProduto.cadastrar(produto));
	}
	
	@GetMapping(value = "/nome/{nome}")
	@Operation(summary = "Busca um produto pelo nome")
	public ResponseEntity<Produto> buscarPorNome(String nome) {
		return ResponseEntity.ok(buscaProduto.buscarPorNome(nome));
	}
	
	@PutMapping
	@Operation(summary = "Atualiza um produto")
	public ResponseEntity<Produto> atualizar(@RequestBody @Valid Produto produto) {
		return ResponseEntity.ok(cadastroProduto.atualizar(produto));
	}	
	
	@DeleteMapping(value = "/{id}")
	@Operation(summary = "Remove um produto pelo seu identificador único")
	public ResponseEntity<String> remover(String id) {
		cadastroProduto.remover(id);
		return ResponseEntity.ok("Produto removido com sucesso!");
	}
}
