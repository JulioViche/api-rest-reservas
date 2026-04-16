package com.apirest.reservas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apirest.reservas.model.Hotel;
import com.apirest.reservas.repository.HotelRepository;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    public List<Hotel> getAllHoteles() {
        return hotelRepository.findAll();
    }

    public Optional<Hotel> getHotelById(Integer id) {
        return hotelRepository.findById(id);
    }

    public Hotel createHotel(Hotel hotel) {
        if (hotel == null || hotel.getNombre() == null || hotel.getNombre().isBlank()
                || hotel.getDireccion() == null || hotel.getDireccion().isBlank()) {
            throw new IllegalArgumentException("nombre y direccion son obligatorios");
        }
        return hotelRepository.save(hotel);
    }

    public Optional<Hotel> updateHotel(Integer id, Hotel hotelDetails) {
        if (hotelDetails == null || hotelDetails.getNombre() == null || hotelDetails.getNombre().isBlank()
                || hotelDetails.getDireccion() == null || hotelDetails.getDireccion().isBlank()) {
            throw new IllegalArgumentException("nombre y direccion son obligatorios");
        }

        return hotelRepository.findById(id).map(hotel -> {
            hotel.setNombre(hotelDetails.getNombre());
            hotel.setDireccion(hotelDetails.getDireccion());
            hotel.setEstrellas(hotelDetails.getEstrellas());
            hotel.setTelefono(hotelDetails.getTelefono());
            return hotelRepository.save(hotel);
        });
    }
}
