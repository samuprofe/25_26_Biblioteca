package es.iesjuanbosco.biblioteca.service;

import es.iesjuanbosco.biblioteca.dto.LibroDTO;
import es.iesjuanbosco.biblioteca.entity.Libro;
import es.iesjuanbosco.biblioteca.repository.LibroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public List<LibroDTO> findAll(){
        List<Libro> libros = libroRepository.findAll();
        List<LibroDTO> librosDTO = new ArrayList<>();
        libros.forEach(libro -> {
            librosDTO.add(convertLibroDTO(libro));
        });
        return  librosDTO;
    }

    private LibroDTO convertLibroDTO(Libro libro){
        return LibroDTO.builder()
                .id(libro.getId())
                .titulo(libro.getTitulo())
                .autor(libro.getAutor())
                .isbn(libro.getIsbn())
                .fechaPublicacion(libro.getFechaPublicacion())
                .build();
    }
}
