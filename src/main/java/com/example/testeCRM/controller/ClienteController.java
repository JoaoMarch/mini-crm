package com.example.testeCRM.controller;

import com.example.testeCRM.model.Cliente;
import com.example.testeCRM.model.Contato;
import com.example.testeCRM.repository.ClienteRepository;
import com.example.testeCRM.repository.ContatoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private ClienteRepository clienteRepository;

    private ContatoRepository contatoRepository;

    public ClienteController(
            ClienteRepository clienteRepository,
            ContatoRepository contatoRepository
    ) {
        this.clienteRepository = clienteRepository;
        this.contatoRepository = contatoRepository;
    }

    // criar cliente
    @PostMapping
    public Cliente criarCliente(@RequestBody Cliente cliente) {

        return clienteRepository.save(cliente);
    }

    // listar clientes
    @GetMapping
    public List<Cliente> listarClientes() {

        return clienteRepository.findAll();
    }

    // adicionar contato
    @PostMapping("/{id}/contatos")
    public Contato adicionarContato(
            @PathVariable Long id,
            @RequestBody Contato contato
    ) {

        Cliente cliente = clienteRepository.findById(id).get();

        contato.setCliente(cliente);

        return contatoRepository.save(contato);
    }

    // listar contatos
    @GetMapping("/{id}/contatos")
    public List<Contato> listarContatos(@PathVariable Long id) {

        return contatoRepository.findByClienteId(id);
    }
}