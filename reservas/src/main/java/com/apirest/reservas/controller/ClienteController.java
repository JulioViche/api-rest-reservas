package com.apirest.reservas.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apirest.reservas.model.Cliente;
import com.apirest.reservas.service.ClienteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Clientes", description = "Endpoints para gestionar clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @Operation(summary = "Obtener listado de todos los clientes", description = "Retorna una lista de todos los clientes registrados en la base de datos")
    @ApiResponse(responseCode = "200", description = "Listado de clientes obtenido exitosamente")
    @GetMapping
    public List<Cliente> getAllClientes() {
        return clienteService.getAllClientes();
    }

    @Operation(summary = "Obtener un cliente específico por ID", description = "Retorna los detalles de un cliente específico identificado por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(example = "{\"error\": \"Cliente no encontrado\"}")))
    })
    @GetMapping("/{id}")
    public ResponseEntity<?> getClienteById(@Parameter(description = "ID del cliente a buscar") @PathVariable Integer id) {
        return clienteService.getClienteById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> new ResponseEntity<>(Map.of("error", "Cliente no encontrado"), HttpStatus.NOT_FOUND));
    }

    @Operation(summary = "Crear un nuevo cliente", description = "Registra un nuevo cliente en la base de datos. Los campos nombre y email son obligatorios. El email debe ser único")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cliente creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o email duplicado", content = @Content(mediaType = "application/json", schema = @Schema(example = "{\"error\": \"nombre y email son obligatorios\"}")))
    })
    @PostMapping
    public ResponseEntity<?> createCliente(@io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Datos del cliente a crear", required = true) @RequestBody Cliente cliente) {
        try {
            Cliente nuevoCliente = clienteService.createCliente(cliente);
            return new ResponseEntity<>(nuevoCliente, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @Operation(summary = "Actualizar un cliente existente", description = "Actualiza todos los datos de un cliente identificado por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente actualizado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o email duplicado"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCliente(@Parameter(description = "ID del cliente a actualizar") @PathVariable Integer id, @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Datos actualizados del cliente", required = true) @RequestBody Cliente clienteDetails) {
        try {
            return clienteService.updateCliente(id, clienteDetails)
                    .<ResponseEntity<?>>map(cliente -> new ResponseEntity<>(cliente, HttpStatus.OK))
                    .orElseGet(() -> new ResponseEntity<>(Map.of("error", "Cliente no encontrado"), HttpStatus.NOT_FOUND));
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
