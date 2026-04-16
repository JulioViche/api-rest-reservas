package com.apirest.reservas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apirest.reservas.dto.ReservaRequest;
import com.apirest.reservas.dto.ReservaResponse;
import com.apirest.reservas.model.Cliente;
import com.apirest.reservas.model.Hotel;
import com.apirest.reservas.model.Reserva;
import com.apirest.reservas.repository.ClienteRepository;
import com.apirest.reservas.repository.HotelRepository;
import com.apirest.reservas.repository.ReservaRepository;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    public List<ReservaResponse> getAllReservas() {
        return reservaRepository.findAll().stream().map(ReservaResponse::fromEntity).toList();
    }

    public Optional<ReservaResponse> getReservaById(Integer id) {
        return reservaRepository.findById(id).map(ReservaResponse::fromEntity);
    }

    public ReservaResponse createReserva(ReservaRequest request) {
        validateReservaRequest(request);

        Optional<Hotel> hotelOptional = hotelRepository.findById(request.getHotelId());
        if (hotelOptional.isEmpty()) {
            throw new IllegalArgumentException("hotel_id no existe");
        }

        Optional<Cliente> clienteOptional = clienteRepository.findById(request.getClienteId());
        if (clienteOptional.isEmpty()) {
            throw new IllegalArgumentException("cliente_id no existe");
        }

        Reserva reserva = new Reserva();
        reserva.setFechaEntrada(request.getFechaEntrada());
        reserva.setFechaSalida(request.getFechaSalida());
        reserva.setNumHuespedes(request.getNumHuespedes() == null ? 1 : request.getNumHuespedes());
        reserva.setHotel(hotelOptional.get());
        reserva.setCliente(clienteOptional.get());

        Reserva nuevaReserva = reservaRepository.save(reserva);
        return ReservaResponse.fromEntity(nuevaReserva);
    }

    public Optional<ReservaResponse> updateReserva(Integer id, ReservaRequest request) {
        validateReservaRequest(request);

        Optional<Hotel> hotelOptional = hotelRepository.findById(request.getHotelId());
        if (hotelOptional.isEmpty()) {
            throw new IllegalArgumentException("hotel_id no existe");
        }

        Optional<Cliente> clienteOptional = clienteRepository.findById(request.getClienteId());
        if (clienteOptional.isEmpty()) {
            throw new IllegalArgumentException("cliente_id no existe");
        }

        return reservaRepository.findById(id).map(reserva -> {
            reserva.setFechaEntrada(request.getFechaEntrada());
            reserva.setFechaSalida(request.getFechaSalida());
            reserva.setNumHuespedes(request.getNumHuespedes() == null ? 1 : request.getNumHuespedes());
            reserva.setHotel(hotelOptional.get());
            reserva.setCliente(clienteOptional.get());

            Reserva updatedReserva = reservaRepository.save(reserva);
            return ReservaResponse.fromEntity(updatedReserva);
        });
    }

    private void validateReservaRequest(ReservaRequest request) {
        if (request == null
                || request.getFechaEntrada() == null
                || request.getFechaSalida() == null
                || request.getHotelId() == null
                || request.getClienteId() == null) {
            throw new IllegalArgumentException("fecha_entrada, fecha_salida, hotel_id y cliente_id son obligatorios");
        }

        if (request.getNumHuespedes() != null && request.getNumHuespedes() < 1) {
            throw new IllegalArgumentException("num_huespedes debe ser mayor o igual a 1");
        }

        if (request.getFechaSalida().isBefore(request.getFechaEntrada())) {
            throw new IllegalArgumentException("fecha_salida no puede ser menor que fecha_entrada");
        }
    }
}
