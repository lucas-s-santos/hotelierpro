package com.example.hospede.controller;

import com.example.hospede.dto.HospedeUpdateDTO;
import com.example.hospede.model.Hospede;
import com.example.hospede.service.HospedeService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/hospede")
public class HospedeController {

    private final HospedeService hospedeService;

    public HospedeController(HospedeService hospedeService) {
        this.hospedeService = hospedeService;
    }

    @GetMapping("/configuracoes")
    public String showConfiguracoesPage(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        Hospede hospede = hospedeService.findByEmail(userDetails.getUsername());
        model.addAttribute("hospede", hospede);
        model.addAttribute("hospedeUpdateDTO", new HospedeUpdateDTO());
        return "configuracoes-hospede";
    }

    @PostMapping("/atualizar")
    public String atualizarHospede(@AuthenticationPrincipal UserDetails userDetails,
                                   @ModelAttribute("hospedeUpdateDTO") HospedeUpdateDTO dto,
                                   RedirectAttributes redirectAttributes) {
        try {
            hospedeService.atualizarHospede(userDetails.getUsername(), dto);
            redirectAttributes.addFlashAttribute("successMessage", "Seus dados foram atualizados com sucesso!");
            // Se o e-mail foi alterado, o usuário precisa fazer login novamente
            if (!userDetails.getUsername().equals(dto.getEmail())) {
                return "redirect:/logout";
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Erro ao atualizar dados: " + e.getMessage());
        }
        return "redirect:/hospede/configuracoes";
    }

    @PostMapping("/deletar")
    public String deletarConta(@AuthenticationPrincipal UserDetails userDetails, RedirectAttributes redirectAttributes) {
        try {
            hospedeService.deletarHospede(userDetails.getUsername());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Não foi possível deletar a conta.");
            return "redirect:/hospede/configuracoes";
        }
        return "redirect:/logout";
    }
}
