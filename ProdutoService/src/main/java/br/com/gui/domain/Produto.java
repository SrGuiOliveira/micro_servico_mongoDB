package br.com.gui.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Positive;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Document(collection = "produto")
@Schema(name="Produto", description="Produto")
public class Produto {

    @Id
    @Schema(description="Identificador único")
    @JsonProperty("id")
    private String id;

    @NotNull
    @Size(min = 2, max = 100)
    @Schema(description="Nome do produto", minLength = 2, maxLength=100, nullable = false)
    @JsonProperty("nome")
    private String nome;

    @NotNull
    @Size(min = 5, max = 255)
    @Schema(description="Descrição do produto", minLength = 5, maxLength=255, nullable = false)
    @JsonProperty("descricao")
    private String descricao;

    @NotNull
    @Positive
    @Schema(description="Preço do produto", nullable = false, example = "99.90")
    @JsonProperty("preco")
    private BigDecimal preco;

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }
}