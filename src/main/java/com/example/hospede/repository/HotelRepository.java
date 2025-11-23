package com.example.hospede.repository;

import com.example.hospede.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {

    List<Hotel> findByCidadeIgnoreCase(String cidade);


    //NATIVE QUERY
    @Query(value = "SELECT h.* FROM hotel h WHERE " +
            "(SELECT COUNT(*) FROM quarto q WHERE q.hotel_id = h.id AND q.disponivel = true) >= :quantidade",
            nativeQuery = true)
    List<Hotel> findHoteisComMinimoQuartosDisponiveis(@Param("quantidade") int quantidade);

    @Query("SELECT h FROM Hotel h LEFT JOIN FETCH h.quartos WHERE h.id = :id")
    Optional<Hotel> findByIdWithQuartos(@Param("id") Long id);
}
