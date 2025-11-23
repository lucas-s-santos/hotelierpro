package com.example.hospede.service;

import com.example.hospede.dto.ReservaDTO;
import com.example.hospede.model.Hospede;
import com.example.hospede.model.Quarto;
import com.example.hospede.model.Reserva;
import com.example.hospede.repository.HospedeRepository;
import com.example.hospede.repository.QuartoRepository;
import com.example.hospede.repository.ReservaRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final QuartoRepository quartoRepository;
    private final HospedeRepository hospedeRepository;

    public ReservaService(ReservaRepository reservaRepository, QuartoRepository quartoRepository, HospedeRepository hospedeRepository) {
        this.reservaRepository = reservaRepository;
        this.quartoRepository = quartoRepository;
        this.hospedeRepository = hospedeRepository;
    }

    @Transactional
    public Reserva criarReserva(ReservaDTO reservaDTO, String userEmail) {
        Quarto quarto = quartoRepository.findById(reservaDTO.getQuartoId())
                .orElseThrow(() -> new IllegalArgumentException("Quarto inválido."));

        if (!quarto.isDisponivel()) {
            throw new IllegalStateException("Este quarto não está disponível para reserva.");
        }

        Hospede hospede = hospedeRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado."));

        long numeroDeNoites = ChronoUnit.DAYS.between(reservaDTO.getDataEntrada(), reservaDTO.getDataSaida());
        if (numeroDeNoites <= 0) {
            throw new IllegalArgumentException("A data de saída deve ser posterior à data de entrada.");
        }

        BigDecimal valorTotal = quarto.getPrecoPorNoite().multiply(new BigDecimal(numeroDeNoites));

        Reserva reserva = new Reserva();
        reserva.setHospede(hospede);
        reserva.setQuarto(quarto);
        reserva.setDataEntrada(reservaDTO.getDataEntrada());
        reserva.setDataSaida(reservaDTO.getDataSaida());
        reserva.setValorTotal(valorTotal);
        reserva.setStatus("CONFIRMADA");

        quarto.setDisponivel(false);
        quartoRepository.save(quarto);

        return reservaRepository.save(reserva);
    }

    public List<Reserva> findReservasByHospedeEmail(String email) {
        Hospede hospede = hospedeRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Hóspede não encontrado com o email: " + email));
        return reservaRepository.findByHospedeOrderByDataEntradaDesc(hospede);
    }
}
