package com.example.hospede.controller;

import com.example.hospede.model.Hospede;
import com.example.hospede.repository.HospedeRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final HospedeRepository hospedeRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(HospedeRepository hospedeRepository, PasswordEncoder passwordEncoder) {
        this.hospedeRepository = hospedeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("hospede", new Hospede());
        return "register";
    }

    @PostMapping("/register")
    public String register(Hospede hospede) {
        hospede.setSenha(passwordEncoder.encode(hospede.getSenha()));
        hospedeRepository.save(hospede);
        return "redirect:/login";
    }
}