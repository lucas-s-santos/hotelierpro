package com.example.hospede.repository;

import com.example.hospede.model.Hospede;
import com.example.hospede.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    List<Reserva> findByHospedeOrderByDataEntradaDesc(Hospede hospede);
    //JPQL
    @Query("SELECT r FROM Reserva r WHERE r.hospede = :hospede AND r.status = 'ATIVA'")
    List<Reserva> findReservasAtivasPorHospede(@Param("hospede") Hospede hospede);
}
