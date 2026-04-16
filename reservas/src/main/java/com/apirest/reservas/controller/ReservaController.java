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

import com.apirest.reservas.dto.ReservaRequest;
import com.apirest.reservas.dto.ReservaResponse;
import com.apirest.reservas.service.ReservaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/reservas")
@Tag(name = "Reservas", description = "Endpoints para gestionar reservas de hotel")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    @Operation(summary = "Obtener listado de todas las reservas", description = "Retorna una lista de todas las reservas registradas en la base de datos")
    @ApiResponse(responseCode = "200", description = "Listado de reservas obtenido exitosamente")
    @GetMapping
    public List<ReservaResponse> getAllReservas() {
        return reservaService.getAllReservas();
    }

    @Operation(summary = "Obtener una reserva específica por ID", description = "Retorna los detalles de una reserva específica identificada por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reserva encontrada"),
            @ApiResponse(responseCode = "404", description = "Reserva no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(example = "{\"error\": \"Reserva no encontrada\"}")))
    })
    @GetMapping("/{id}")
    public ResponseEntity<?> getReservaById(@Parameter(description = "ID de la reserva a buscar") @PathVariable Integer id) {
        return reservaService.getReservaById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> new ResponseEntity<>(Map.of("error", "Reserva no encontrada"), HttpStatus.NOT_FOUND));
    }

    @Operation(summary = "Crear una nueva reserva", description = "Registra una nueva reserva. Los campos fecha_entrada, fecha_salida, hotel_id y cliente_id son obligatorios. fecha_salida debe ser posterior a fecha_entrada")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Reserva creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos, incompletos o referencias inexistentes", content = @Content(mediaType = "application/json", schema = @Schema(example = "{\"error\": \"fecha_entrada, fecha_salida, hotel_id y cliente_id son obligatorios\"}")))
    })
    @PostMapping
    public ResponseEntity<?> createReserva(@io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Datos de la reserva a crear", required = true) @RequestBody ReservaRequest request) {
        try {
            ReservaResponse nuevaReserva = reservaService.createReserva(request);
            return new ResponseEntity<>(nuevaReserva, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @Operation(summary = "Actualizar una reserva existente", description = "Actualiza todos los datos de una reserva identificada por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reserva actualizada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos, incompletos o referencias inexistentes"),
            @ApiResponse(responseCode = "404", description = "Reserva no encontrada")
    })
    @PutMapping("/{id}")
    public ResponseEntity<?> updateReserva(@Parameter(description = "ID de la reserva a actualizar") @PathVariable Integer id, @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Datos actualizados de la reserva", required = true) @RequestBody ReservaRequest request) {
        try {
            return reservaService.updateReserva(id, request)
                    .<ResponseEntity<?>>map(reserva -> new ResponseEntity<>(reserva, HttpStatus.OK))
                    .orElseGet(() -> new ResponseEntity<>(Map.of("error", "Reserva no encontrada"), HttpStatus.NOT_FOUND));
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
