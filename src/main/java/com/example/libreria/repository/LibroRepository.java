package com.example.libreria.repository;

import com.example.libreria.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    List<Libro> findByTitoloContainingIgnoreCase(String titolo);

    List<Libro> findByAutoreContainingIgnoreCase(String autore);

    List<Libro> findByCategoriaContainingIgnoreCase(String categoria);

    List<Libro> findByIsbn(String isbn);

}