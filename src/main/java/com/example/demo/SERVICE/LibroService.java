package com.example.demo.SERVICE;

import com.example.demo.MODEL.Categoria;
import com.example.demo.MODEL.Libro;
import com.example.demo.REPOSITORY.CategoriaRepository;
import com.example.demo.REPOSITORY.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * SERVICIO: LibroService
 * Contiene la lógica de negocio para la entidad Libro.
 * Relación ManyToOne con Categoria → al guardar un Libro
 * se referencia categoria_id en la tabla libros.
 */
@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final CategoriaRepository categoriaRepository;

    public LibroService(LibroRepository libroRepository, CategoriaRepository categoriaRepository) {
        this.libroRepository = libroRepository;
        this.categoriaRepository = categoriaRepository;
    }

    // ─── CREATE ───────────────────────────────────────────────────────────────
    /**
     * SQL → INSERT INTO libros (titulo, autor, "anio-publicacion", categoria_id) VALUES (?, ?, ?, ?);
     */
    public Libro crear(Libro libro, Long categoriaId) {
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + categoriaId));
        libro.setCategoria(categoria);
        return libroRepository.save(libro);
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM libros;
     * (EAGER fetch incluye JOIN con categorias automáticamente)
     */
    public List<Libro> obtenerTodos() {
        return libroRepository.findAll();
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM libros WHERE id = ?;
     */
    public Optional<Libro> obtenerPorId(Long id) {
        return libroRepository.findById(id);
    }

    // ─── READ BY AUTOR ────────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM libros WHERE autor = ?;
     */
    public List<Libro> obtenerPorAutor(String autor) {
        return libroRepository.findByAutor(autor);
    }

    // ─── READ BY CATEGORIA ────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM libros WHERE categoria_id = ?;
     */
    public List<Libro> obtenerPorCategoria(Long categoriaId) {
        return libroRepository.findByCategoriaId(categoriaId);
    }

    // ─── SEARCH BY TITULO ─────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM libros WHERE LOWER(titulo) LIKE LOWER('%?%');
     */
    public List<Libro> buscarPorTitulo(String titulo) {
        return libroRepository.buscarPorTitulo(titulo);
    }

    // ─── UPDATE ───────────────────────────────────────────────────────────────
    /**
     * SQL → UPDATE libros SET titulo=?, autor=?, "anio-publicacion"=?, categoria_id=? WHERE id=?;
     */
    public Libro actualizar(Long id, Libro datosNuevos, Long categoriaId) {
        Libro existente = libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con ID: " + id));
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + categoriaId));
        existente.setTitulo(datosNuevos.getTitulo());
        existente.setAutor(datosNuevos.getAutor());
        existente.setAnioPublicacion(datosNuevos.getAnioPublicacion());
        existente.setCategoria(categoria);
        return libroRepository.save(existente);
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────
    /**
     * SQL → DELETE FROM libros WHERE id = ?;
     */
    public void eliminar(Long id) {
        if (!libroRepository.existsById(id)) {
            throw new RuntimeException("Libro no encontrado con ID: " + id);
        }
        libroRepository.deleteById(id);
    }
}
