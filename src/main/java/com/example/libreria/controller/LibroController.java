package com.example.libreria.controller;

import com.example.libreria.entity.Libro;
import com.example.libreria.repository.LibroRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libri")
public class LibroController {

    private final LibroRepository repository;

    public LibroController(LibroRepository repository) {
        this.repository = repository;
    }


    @GetMapping
    public List<Libro> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Libro getById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }


    @GetMapping("/titolo")
    public List<Libro> cercaPerTitolo(@RequestParam String titolo) {
        return repository.findByTitoloContainingIgnoreCase(titolo);
    }


    @GetMapping("/autore")
    public List<Libro> cercaPerAutore(@RequestParam String autore) {
        return repository.findByAutoreContainingIgnoreCase(autore);
    }


    @GetMapping("/categoria")
    public List<Libro> cercaPerCategoria(@RequestParam String categoria) {
        return repository.findByCategoriaContainingIgnoreCase(categoria);
    }


    @GetMapping("/isbn")
    public List<Libro> cercaPerIsbn(@RequestParam String isbn) {
        return repository.findByIsbn(isbn);
    }


    @PostMapping
    public Libro creaLibro(@RequestBody Libro libro) {
        return repository.save(libro);
    }


    @PutMapping("/{id}")
    public Libro aggiornaLibro(@PathVariable Long id,
                               @RequestBody Libro libroAggiornato) {

        Libro libro = repository.findById(id).orElse(null);

        if (libro != null) {
            libro.setTitolo(libroAggiornato.getTitolo());
            libro.setAutore(libroAggiornato.getAutore());
            libro.setIsbn(libroAggiornato.getIsbn());
            libro.setCategoria(libroAggiornato.getCategoria());
            libro.setAnnoPubblicazione(libroAggiornato.getAnnoPubblicazione());
            libro.setPrezzo(libroAggiornato.getPrezzo());

            return repository.save(libro);
        }

        return null;
    }

   
    @DeleteMapping("/{id}")
    public void eliminaLibro(@PathVariable Long id) {
        repository.deleteById(id);
    }
}