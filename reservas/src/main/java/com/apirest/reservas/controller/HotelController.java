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

import com.apirest.reservas.model.Hotel;
import com.apirest.reservas.service.HotelService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/hoteles")
@Tag(name = "Hoteles", description = "Endpoints para gestionar hoteles")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    @Operation(summary = "Obtener listado de todos los hoteles", description = "Retorna una lista de todos los hoteles registrados en la base de datos")
    @ApiResponse(responseCode = "200", description = "Listado de hoteles obtenido exitosamente")
    @GetMapping
    public List<Hotel> getAllHoteles() {
        return hotelService.getAllHoteles();
    }

    @Operation(summary = "Obtener un hotel específico por ID", description = "Retorna los detalles de un hotel específico identificado por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Hotel encontrado"),
            @ApiResponse(responseCode = "404", description = "Hotel no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(example = "{\"error\": \"Hotel no encontrado\"}")))
    })
    @GetMapping("/{id}")
    public ResponseEntity<?> getHotelById(@Parameter(description = "ID del hotel a buscar") @PathVariable Integer id) {
        return hotelService.getHotelById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> new ResponseEntity<>(Map.of("error", "Hotel no encontrado"), HttpStatus.NOT_FOUND));
    }

    @Operation(summary = "Crear un nuevo hotel", description = "Registra un nuevo hotel en la base de datos. Los campos nombre y direccion son obligatorios")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Hotel creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o incompletos", content = @Content(mediaType = "application/json", schema = @Schema(example = "{\"error\": \"nombre y direccion son obligatorios\"}")))
    })
    @PostMapping
    public ResponseEntity<?> createHotel(@io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Datos del hotel a crear", required = true) @RequestBody Hotel hotel) {
        try {
            Hotel nuevoHotel = hotelService.createHotel(hotel);
            return new ResponseEntity<>(nuevoHotel, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @Operation(summary = "Actualizar un hotel existente", description = "Actualiza todos los datos de un hotel identificado por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Hotel actualizado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o incompletos"),
            @ApiResponse(responseCode = "404", description = "Hotel no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<?> updateHotel(@Parameter(description = "ID del hotel a actualizar") @PathVariable Integer id, @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Datos actualizados del hotel", required = true) @RequestBody Hotel hotelDetails) {
        try {
            return hotelService.updateHotel(id, hotelDetails)
                    .<ResponseEntity<?>>map(hotel -> new ResponseEntity<>(hotel, HttpStatus.OK))
                    .orElseGet(() -> new ResponseEntity<>(Map.of("error", "Hotel no encontrado"), HttpStatus.NOT_FOUND));
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
