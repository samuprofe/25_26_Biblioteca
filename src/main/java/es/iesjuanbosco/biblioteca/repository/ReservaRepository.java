package es.iesjuanbosco.biblioteca.repository;

import es.iesjuanbosco.biblioteca.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}
