package com.example.libreria.service.LibroServiceImpl;

import com.example.libreria.LibroMapper;
import com.example.libreria.dto.LibroDto;
import com.example.libreria.entity.Libro;
import com.example.libreria.error.RisorsaNonTrovataException;
import com.example.libreria.repository.LibroRepository;
import com.example.libreria.service.LibroService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LibroServiceImpl implements LibroService {

    private final LibroRepository repository;

    public LibroServiceImpl(LibroRepository repository) {
        this.repository = repository;
    }

    @Override
    public LibroDto salvaLibro(LibroDto dto) {
        Libro libro = LibroMapper.toEntity(dto);
        return LibroMapper.toDto(repository.save(libro));
    }

    @Override
    public LibroDto trovaPerId(Long id) {
        Libro libro = repository.findById(id)
                .orElseThrow(() -> new RisorsaNonTrovataException("Libro non trovato"));
        return LibroMapper.toDto(libro);
    }

    @Override
    public List<LibroDto> trovaTutti() {
        return repository.findAll()
                .stream()
                .map(LibroMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<LibroDto> cercaPerTitolo(String titolo) {
        return repository.findByTitoloContainingIgnoreCase(titolo)
                .stream()
                .map(LibroMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<LibroDto> cercaPerAutore(String autore) {
        return repository.findByAutoreContainingIgnoreCase(autore)
                .stream()
                .map(LibroMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public LibroDto cercaPerIsbn(String isbn) {
        Libro libro = (Libro) repository.findByIsbn(isbn);
        if (libro == null) {
            throw new RisorsaNonTrovataException("ISBN non trovato");
        }
        return LibroMapper.toDto(libro);
    }

    @Override
    public LibroDto aggiorna(Long id, LibroDto dto) {
        Libro libro = repository.findById(id)
                .orElseThrow(() -> new RisorsaNonTrovataException("Libro non trovato"));

        libro.setTitolo(dto.getTitolo());
        libro.setAutore(dto.getAutore());
        libro.setIsbn(dto.getIsbn());
        libro.setCategoria(dto.getCategoria());
        libro.setAnnoPubblicazione(dto.getAnnoPubblicazione());
        libro.setPrezzo(dto.getPrezzo());

        return LibroMapper.toDto(repository.save(libro));
    }

    @Override
    public void elimina(Long id) {
        repository.deleteById(id);
    }
}