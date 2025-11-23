package com.example.hospede.controller;

import com.example.hospede.repository.HotelRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final HotelRepository hotelRepository;

    public DashboardController(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("hoteis", hotelRepository.findAll());
        return "dashboard";
    }
}