package com.example.hospede.service;

import com.example.hospede.model.Hotel;
import com.example.hospede.repository.HotelRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    private final HotelRepository hotelRepository;

    public AdminService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public Hotel salvarHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }
}