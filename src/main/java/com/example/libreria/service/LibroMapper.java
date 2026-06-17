package com.example.libreria;

import com.example.libreria.dto.LibroDto;
import com.example.libreria.entity.Libro;

public class LibroMapper {

    public static LibroDto toDto(Libro libro) {
        LibroDto dto = new LibroDto();
        dto.setId(libro.getId());
        dto.setTitolo(libro.getTitolo());
        dto.setAutore(libro.getAutore());
        dto.setIsbn(libro.getIsbn());
        dto.setCategoria(libro.getCategoria());
        dto.setAnnoPubblicazione(libro.getAnnoPubblicazione());
        dto.setPrezzo(libro.getPrezzo());
        return dto;
    }

    public static Libro toEntity(LibroDto dto) {
        Libro libro = new Libro();
        libro.setId(dto.getId());
        libro.setTitolo(dto.getTitolo());
        libro.setAutore(dto.getAutore());
        libro.setIsbn(dto.getIsbn());
        libro.setCategoria(dto.getCategoria());
        libro.setAnnoPubblicazione(dto.getAnnoPubblicazione());
        libro.setPrezzo(dto.getPrezzo());
        return libro;
    }
}