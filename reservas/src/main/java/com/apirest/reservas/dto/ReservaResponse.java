package com.apirest.reservas.dto;

import java.time.LocalDate;

import com.apirest.reservas.model.Reserva;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class ReservaResponse {

    private Integer id;

    @JsonProperty("fecha_entrada")
    private LocalDate fechaEntrada;

    @JsonProperty("fecha_salida")
    private LocalDate fechaSalida;

    @JsonProperty("num_huespedes")
    private Integer numHuespedes;

    @JsonProperty("hotel_id")
    private Integer hotelId;

    @JsonProperty("cliente_id")
    private Integer clienteId;

    public static ReservaResponse fromEntity(Reserva reserva) {
        ReservaResponse response = new ReservaResponse();
        response.setId(reserva.getId());
        response.setFechaEntrada(reserva.getFechaEntrada());
        response.setFechaSalida(reserva.getFechaSalida());
        response.setNumHuespedes(reserva.getNumHuespedes());
        response.setHotelId(reserva.getHotel().getId());
        response.setClienteId(reserva.getCliente().getId());
        return response;
    }
}
