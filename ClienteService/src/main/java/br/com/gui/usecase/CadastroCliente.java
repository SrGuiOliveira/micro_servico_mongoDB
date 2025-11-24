package br.com.gui.usecase;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.gui.domain.Cliente;
import br.com.gui.repository.IClienteRepository;
import jakarta.validation.Valid;

/**
 * @author gui.oliveira
 *
 */
import java.util.UUID;

@Service
public class CadastroCliente {

    private IClienteRepository clienteRepository;

    @Autowired
    public CadastroCliente(IClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente cadastrar(@Valid Cliente cliente) {
        if (cliente.getId() == null || cliente.getId().isBlank()) {
            cliente.setId(UUID.randomUUID().toString());
        }
        return this.clienteRepository.save(cliente);
    }

    public Cliente atualizar(@Valid Cliente cliente) {
        return this.clienteRepository.save(cliente);
    }

    public void remover(String id) {
        this.clienteRepository.deleteById(id);
    }
}
