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

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    @GetMapping
    public List<ReservaResponse> getAllReservas() {
        return reservaService.getAllReservas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getReservaById(@PathVariable Integer id) {
        return reservaService.getReservaById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> new ResponseEntity<>(Map.of("error", "Reserva no encontrada"), HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<?> createReserva(@RequestBody ReservaRequest request) {
        try {
            ReservaResponse nuevaReserva = reservaService.createReserva(request);
            return new ResponseEntity<>(nuevaReserva, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateReserva(@PathVariable Integer id, @RequestBody ReservaRequest request) {
        try {
            return reservaService.updateReserva(id, request)
                    .<ResponseEntity<?>>map(reserva -> new ResponseEntity<>(reserva, HttpStatus.OK))
                    .orElseGet(() -> new ResponseEntity<>(Map.of("error", "Reserva no encontrada"), HttpStatus.NOT_FOUND));
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
