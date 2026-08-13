package com.exercicio.clientes.service;


import com.exercicio.clientes.dto.ClienteRequestDTO;
import com.exercicio.clientes.dto.ClienteResponseDTO;
import com.exercicio.clientes.entity.Cliente;
import com.exercicio.clientes.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import com.exercicio.clientes.exception.ClienteAlreadyExistsException;

@Service
  public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public ClienteResponseDTO criarCliente(ClienteRequestDTO request) {
        if
        (clienteRepository.existsByEmail(request.getEmail())) {
            throw new ClienteAlreadyExistsException("já existe um cliente com o e-mail: " + request.getEmail());
        }
        Cliente cliente = new Cliente(
                request.getNome(),
                request.getEmail(),
                request.getIdade()
        );

        Cliente clienteSalvo = clienteRepository.save(cliente);
        return new ClienteResponseDTO(
                clienteSalvo.getId(),
                clienteSalvo.getNome(),
                clienteSalvo.getEmail(),
                clienteSalvo.getIdade(),
                clienteSalvo.getAtivo()
        );

    }
}
