package com.example.hospede.controller;

import com.example.hospede.model.Hotel;
import com.example.hospede.model.Quarto;
import com.example.hospede.model.TipoQuarto;
import com.example.hospede.repository.HotelRepository;
import com.example.hospede.repository.QuartoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final HotelRepository hotelRepository;
    private final QuartoRepository quartoRepository;

    public AdminController(HotelRepository hotelRepository, QuartoRepository quartoRepository) {
        this.hotelRepository = hotelRepository;
        this.quartoRepository = quartoRepository;
    }

    @GetMapping("/hoteis")
    public String listarHoteis(Model model) {
        model.addAttribute("hoteis", hotelRepository.findAll());
        return "admin/hoteis-lista";
    }

    @GetMapping("/hoteis/{id}/gerenciar")
    public String gerenciarHotel(@PathVariable Long id, Model model) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Hotel com ID " + id + " não encontrado."));
        List<Quarto> quartosDoHotel = quartoRepository.findByHotel(hotel);
        model.addAttribute("hotel", hotel);
        model.addAttribute("quartos", quartosDoHotel);
        model.addAttribute("tiposQuarto", TipoQuarto.values());
        model.addAttribute("novoQuarto", new Quarto());
        return "admin/hotel-gerenciar";
    }

    @PostMapping("/hoteis/{hotelId}/quartos/novo")
    public String salvarQuarto(@PathVariable Long hotelId, @ModelAttribute Quarto novoQuarto, RedirectAttributes redirectAttributes) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new IllegalArgumentException("Hotel com ID " + hotelId + " não encontrado."));
        novoQuarto.setHotel(hotel);
        novoQuarto.setDisponivel(true);
        quartoRepository.save(novoQuarto);
        redirectAttributes.addFlashAttribute("successMessage", "Quarto adicionado com sucesso!");
        return "redirect:/admin/hoteis/" + hotelId + "/gerenciar";
    }

    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("totalHoteis", hotelRepository.count());
        model.addAttribute("totalQuartos", quartoRepository.count());
        return "admin/dashboard-admin";
    }

    @GetMapping("/hoteis/novo")
    public String novoHotelForm(Model model) {
        model.addAttribute("hotel", new Hotel());
        return "admin/novo-hotel";
    }

    @PostMapping("/hoteis/novo")
    public String salvarHotel(Hotel hotel, RedirectAttributes redirectAttributes) {
        hotelRepository.save(hotel);
        redirectAttributes.addFlashAttribute("successMessage", "Hotel cadastrado com sucesso!");
        return "redirect:/admin/hoteis";
    }

    @GetMapping("/hoteis/editar/{id}")
    public String editarHotelForm(@PathVariable Long id, Model model) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Hotel com ID " + id + " não encontrado."));
        model.addAttribute("hotel", hotel);
        return "admin/hotel-editar";
    }

    @PostMapping("/hoteis/editar/{id}")
    public String atualizarHotel(@PathVariable Long id, @ModelAttribute Hotel hotelAtualizado, RedirectAttributes redirectAttributes) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Hotel com ID " + id + " não encontrado."));

        hotel.setNome(hotelAtualizado.getNome());
        hotel.setCidade(hotelAtualizado.getCidade());
        hotel.setEndereco(hotelAtualizado.getEndereco());
        hotel.setImagemUrl(hotelAtualizado.getImagemUrl());

        hotelRepository.save(hotel);
        redirectAttributes.addFlashAttribute("successMessage", "Hotel atualizado com sucesso!");
        return "redirect:/admin/hoteis";
    }

    @PostMapping("/hoteis/excluir/{id}")
    public String excluirHotel(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (!hotelRepository.existsById(id)) {
            throw new IllegalArgumentException("Hotel com ID " + id + " não encontrado.");
        }
        hotelRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Hotel excluído com sucesso!");
        return "redirect:/admin/hoteis";
    }
}
