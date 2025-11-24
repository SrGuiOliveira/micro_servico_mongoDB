package br.com.gui.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import io.swagger.v3.oas.annotations.media.Schema;

@Document(collection = "cliente")
@Schema(name="Cliente", description="Cliente")
public class Cliente {

    @Id
    @Schema(description="Identificador único")
    @JsonProperty("id")
    private String id;

    @NotNull
    @Size(min = 2, max = 50)
    @Schema(description="Nome", minLength = 2, maxLength=50, nullable = false)
    @JsonProperty("nome")
    private String nome;

    @NotNull
    @Indexed(unique = true)
    @Schema(description="CPF", nullable = false)
    @JsonProperty("cpf")
    private String cpf;

    @NotNull
    @Schema(description="Telefone", nullable = false)
    @JsonProperty("tel")
    private String tel;

    @NotNull
    @Size(min = 1, max = 50)
    @Indexed(unique = true)
    @Schema(description="Email", minLength = 1, maxLength=50, nullable = false)
    @Pattern(regexp = ".+@.+\\..+", message = "Email inválido")
    @JsonProperty("email")
    private String email;

    @NotNull
    @Size(min = 1, max = 50)
    @Schema(description="Endereço", minLength = 1, maxLength=50, nullable = false)
    @JsonProperty("end")
    private String end;

    @NotNull
    @Schema(description="Numero residencial", nullable = false)
    @JsonProperty("numero")
    private Integer numero;

    @NotNull
    @Size(min = 1, max = 50)
    @Schema(description="Cidade", minLength = 1, maxLength=50, nullable = false)
    @JsonProperty("cidade")
    private String cidade;

    @NotNull
    @Size(min = 1, max = 50)
    @Schema(description="Estado", minLength = 1, maxLength=50, nullable = false)
    @JsonProperty("estado")
    private String estado;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getTel() {
		return tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getEnd() {
		return end;
	}

	public void setEnd(String end) {
		this.end = end;
	}

	public Integer getNumero() {
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		this.cidade = cidade;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
}