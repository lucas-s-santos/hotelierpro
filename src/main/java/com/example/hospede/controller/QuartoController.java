package com.example.hospede.controller;

import com.example.hospede.dto.ReservaDTO;
import com.example.hospede.model.Hotel;
import com.example.hospede.model.Quarto;
import com.example.hospede.repository.HotelRepository;
import com.example.hospede.repository.QuartoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Controller
public class QuartoController {

    @Autowired
    private QuartoRepository quartoRepository;

    @Autowired
    private HotelRepository hotelRepository;

    @GetMapping("/hotel/{hotelId}/quartos")
    public String listarQuartosPorHotel(@PathVariable("hotelId") Long hotelId, Model model) {
        Optional<Hotel> hotelOptional = hotelRepository.findById(hotelId);

        if (hotelOptional.isEmpty()) {
            return "redirect:/dashboard";
        }

        Hotel hotel = hotelOptional.get();
        List<Quarto> quartos = quartoRepository.findByHotel(hotel);

        model.addAttribute("hotel", hotel);
        model.addAttribute("quartos", quartos);

        return "quartos-lista";
    }

    @GetMapping("/quarto/{quartoId}")
    public String verDetalhesQuarto(@PathVariable("quartoId") Long quartoId, Model model) {
        Optional<Quarto> quartoOptional = quartoRepository.findById(quartoId);

        if (quartoOptional.isEmpty()) {
            return "redirect:/dashboard";
        }

        model.addAttribute("quarto", quartoOptional.get());
        model.addAttribute("reservaDTO", new ReservaDTO());

        return "quarto-detalhes";
    }
}
