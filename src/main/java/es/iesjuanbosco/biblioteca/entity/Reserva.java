package es.iesjuanbosco.biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate fechaReserva;
    private LocalDate fechaPrevistaDevolucion;
    private LocalDate fechaDevolucion;
    private boolean devuelto;

    @ManyToOne
    private Usuario usuario;

    @ManyToOne
    private Libro libro;
}
