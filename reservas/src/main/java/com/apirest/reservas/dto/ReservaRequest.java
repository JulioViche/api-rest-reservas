package com.apirest.reservas.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class ReservaRequest {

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
}
