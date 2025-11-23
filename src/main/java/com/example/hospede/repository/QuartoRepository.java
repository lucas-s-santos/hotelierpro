package com.example.hospede.repository;

import com.example.hospede.model.Hotel;
import com.example.hospede.model.Quarto;
import com.example.hospede.model.TipoQuarto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface QuartoRepository extends JpaRepository<Quarto, Long> {


    //DERIVER QUERY
    List<Quarto> findByHotel(Hotel hotel);

    List<Quarto> findByDisponivelTrueAndPrecoPorNoiteLessThanEqual(BigDecimal precoMaximo);

    //JPQL
    @Query("SELECT q FROM Quarto q WHERE q.hotel = :hotel AND q.tipo = :tipo AND q.disponivel = true")
    List<Quarto> findQuartosDisponiveisPorHotelETipo(@Param("hotel") Hotel hotel, @Param("tipo") TipoQuarto tipo);
}
