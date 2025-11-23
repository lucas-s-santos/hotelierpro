package com.example.hospede.service;

import com.example.hospede.dto.HospedeUpdateDTO;
import com.example.hospede.model.Hospede;
import com.example.hospede.repository.HospedeRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HospedeService {

    private final HospedeRepository hospedeRepository;
    private final PasswordEncoder passwordEncoder;

    public HospedeService(HospedeRepository hospedeRepository, PasswordEncoder passwordEncoder) {
        this.hospedeRepository = hospedeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public Hospede findByEmail(String email) {
        return hospedeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Hóspede não encontrado"));
    }

    @Transactional
    public void atualizarHospede(String email, HospedeUpdateDTO dto) {
        Hospede hospede = findByEmail(email);

        hospede.setNome(dto.getNome());
        hospede.setEmail(dto.getEmail());
        hospede.setTelefone(dto.getTelefone());

        if (dto.getNovaSenha() != null && !dto.getNovaSenha().isEmpty()) {
            if (dto.getSenhaAtual() == null || !passwordEncoder.matches(dto.getSenhaAtual(), hospede.getSenha())) {
                throw new RuntimeException("A senha atual está incorreta.");
            }
            hospede.setSenha(passwordEncoder.encode(dto.getNovaSenha()));
        }

        hospedeRepository.save(hospede);
    }

    @Transactional
    public void deletarHospede(String email) {
        Hospede hospede = findByEmail(email);
        hospedeRepository.delete(hospede);
    }
}
