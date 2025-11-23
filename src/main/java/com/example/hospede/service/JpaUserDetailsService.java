package com.example.hospede.service;

import com.example.hospede.model.Hospede;
import com.example.hospede.repository.HospedeRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class JpaUserDetailsService implements UserDetailsService {

    private final HospedeRepository hospedeRepository;

    public JpaUserDetailsService(HospedeRepository hospedeRepository) {
        this.hospedeRepository = hospedeRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return hospedeRepository
                .findByEmail(email)
                .map(this::toUserDetails)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com o e-mail: " + email));
    }

    private UserDetails toUserDetails(Hospede hospede) {
        return User.withUsername(hospede.getEmail())
                .password(hospede.getSenha())
                .roles(hospede.getRoles().replace("ROLE_", ""))
                .build();
    }
}