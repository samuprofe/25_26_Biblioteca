package es.iesjuanbosco.biblioteca.controller;

import es.iesjuanbosco.biblioteca.dto.LibroDTO;
import es.iesjuanbosco.biblioteca.entity.Libro;
import es.iesjuanbosco.biblioteca.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LibroController {
    @Autowired
    private LibroService libroService;

    @GetMapping("/libros")
    public ResponseEntity<List<LibroDTO>> getLibros(){
        List<LibroDTO> librosDto = libroService.findAll();
        return ResponseEntity.ok(librosDto);
    }
}
