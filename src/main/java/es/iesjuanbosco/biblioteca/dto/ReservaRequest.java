package es.iesjuanbosco.biblioteca.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ReservaRequest {
    private Long id_usuario;
    private Long id_libro;
}


