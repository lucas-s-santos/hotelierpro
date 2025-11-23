package com.example.hospede.controller;

import com.example.hospede.dto.ReservaDTO;
import com.example.hospede.model.Quarto;
import com.example.hospede.repository.QuartoRepository;
import com.example.hospede.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    @Autowired
    private QuartoRepository quartoRepository;

    @GetMapping("/minhas-reservas")
    public String listarMinhasReservas(Model model, Authentication authentication) {
        String userEmail = authentication.getName();
        model.addAttribute("reservas", reservaService.findReservasByHospedeEmail(userEmail));
        return "minhas-reservas";
    }

    @GetMapping("/reservar/{quartoId}")
    public String mostrarPaginaReserva(@PathVariable("quartoId") Long quartoId, Model model) {
        Optional<Quarto> quartoOptional = quartoRepository.findById(quartoId);
        if (quartoOptional.isEmpty() || !quartoOptional.get().isDisponivel()) {
            return "redirect:/dashboard";
        }

        model.addAttribute("quarto", quartoOptional.get());
        model.addAttribute("reservaDTO", new ReservaDTO());
        return "reserva-pagina";
    }

    @PostMapping("/reservar")
    public String processarReserva(@ModelAttribute("reservaDTO") ReservaDTO reservaDTO, Authentication authentication, RedirectAttributes redirectAttributes) {
        try {
            String userEmail = authentication.getName();
            reservaService.criarReserva(reservaDTO, userEmail);
            redirectAttributes.addFlashAttribute("successMessage", "Reserva confirmada com sucesso!");
            return "redirect:/minhas-reservas";
        } catch (IllegalArgumentException | IllegalStateException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/reservar/" + reservaDTO.getQuartoId();
        }
    }
}
