package es.iesjuanbosco.biblioteca.controller;

import es.iesjuanbosco.biblioteca.dto.ReservaRequest;
import es.iesjuanbosco.biblioteca.entity.Reserva;
import es.iesjuanbosco.biblioteca.repository.ReservaRepository;
import es.iesjuanbosco.biblioteca.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReservaController {
    @Autowired
    private ReservaService reservaService;

    @PostMapping
    public ResponseEntity<Reserva> addReserva(@RequestBody @Valid ReservaRequest reserva){
        return ResponseEntity.ok(reservaService.addReserva(reserva));
    }
}
