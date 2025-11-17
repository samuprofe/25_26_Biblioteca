package es.iesjuanbosco.biblioteca.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class ReservaDTO {
    private Long id;
    private LocalDate fechaReserva;
    private LocalDate fechaPrevistaDevolucion;
    private LocalDate fechaDevolucion;
    private boolean devuelto;
}
