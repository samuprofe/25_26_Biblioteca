package es.iesjuanbosco.biblioteca.service;

import es.iesjuanbosco.biblioteca.dto.ReservaRequest;
import es.iesjuanbosco.biblioteca.entity.Libro;
import es.iesjuanbosco.biblioteca.entity.Reserva;
import es.iesjuanbosco.biblioteca.entity.Usuario;
import es.iesjuanbosco.biblioteca.repository.LibroRepository;
import es.iesjuanbosco.biblioteca.repository.ReservaRepository;
import es.iesjuanbosco.biblioteca.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class ReservaService {
    @Autowired
    private ReservaRepository reservaRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private LibroRepository libroRepository;

    public Reserva addReserva(ReservaRequest reserva){
        Libro libro = libroRepository.findById(reserva.getId_libro()).orElseThrow(() ->  new RuntimeException("Libro no encontrado"));
        Usuario usuario = usuarioRepository.findById(reserva.getId_usuario()).orElseThrow(() ->  new RuntimeException("Usuario no encontrado"));
        Reserva reservaNueva = Reserva.builder()
                .usuario(usuario)
                .libro(libro)
                .build();
        return reservaRepository.save(reservaNueva);
    }
}
