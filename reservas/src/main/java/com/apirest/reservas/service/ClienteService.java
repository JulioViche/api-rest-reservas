package com.apirest.reservas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.apirest.reservas.model.Cliente;
import com.apirest.reservas.repository.ClienteRepository;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> getAllClientes() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> getClienteById(Integer id) {
        return clienteRepository.findById(id);
    }

    public Cliente createCliente(Cliente cliente) {
        if (cliente == null || cliente.getNombre() == null || cliente.getNombre().isBlank()
                || cliente.getEmail() == null || cliente.getEmail().isBlank()) {
            throw new IllegalArgumentException("nombre y email son obligatorios");
        }

        try {
            return clienteRepository.save(cliente);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException("email ya registrado o datos inválidos");
        }
    }

    public Optional<Cliente> updateCliente(Integer id, Cliente clienteDetails) {
        if (clienteDetails == null || clienteDetails.getNombre() == null || clienteDetails.getNombre().isBlank()
                || clienteDetails.getEmail() == null || clienteDetails.getEmail().isBlank()) {
            throw new IllegalArgumentException("nombre y email son obligatorios");
        }

        return clienteRepository.findById(id).map(cliente -> {
            cliente.setNombre(clienteDetails.getNombre());
            cliente.setEmail(clienteDetails.getEmail());
            cliente.setTelefono(clienteDetails.getTelefono());
            try {
                return clienteRepository.save(cliente);
            } catch (DataIntegrityViolationException e) {
                throw new IllegalArgumentException("email ya registrado o datos inválidos");
            }
        });
    }
}
