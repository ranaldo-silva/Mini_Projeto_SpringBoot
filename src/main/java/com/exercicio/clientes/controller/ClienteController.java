package com.exercicio.clientes.controller;

import com.exercicio.clientes.dto.ClienteRequestDTO;
import com.exercicio.clientes.dto.ClienteResponseDTO;
import com.exercicio.clientes.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/clientes")

public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ClienteResponseDTO criar(
            @Valid @RequestBody
            ClienteRequestDTO request) {
        return
                clienteService.criarCliente(request);
    }
}
