package com.example.libreria.service;

import com.example.libreria.dto.LibroDto;

import java.util.List;

public interface LibroService {

    LibroDto salvaLibro(LibroDto dto);
    LibroDto trovaPerId(Long id);
    List<LibroDto> trovaTutti();
    List<LibroDto> cercaPerTitolo(String titolo);
    List<LibroDto> cercaPerAutore(String autore);
    LibroDto cercaPerIsbn(String isbn);
    LibroDto aggiorna(Long id, LibroDto dto);
    void elimina(Long id);
}