package com.example.demo.CONTROLLER;

import com.example.demo.MODEL.Libro;
import com.example.demo.SERVICE.LibroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLADOR: LibroController
 * Expone endpoints REST para el CRUD de Libro.
 * Base URL: /api/libros
 *
 * ┌──────────┬──────────────────────────────────────┬──────────────────────────────────────────────────────┐
 * │ Método   │ Endpoint                             │ SQL ejecutado                                        │
 * ├──────────┼──────────────────────────────────────┼──────────────────────────────────────────────────────┤
 * │ POST     │ /api/libros?categoriaId={id}          │ INSERT INTO libros (...)                             │
 * │ GET      │ /api/libros                          │ SELECT * FROM libros                                 │
 * │ GET      │ /api/libros/{id}                     │ SELECT * FROM libros WHERE id=?                      │
 * │ GET      │ /api/libros/autor/{autor}            │ SELECT * FROM libros WHERE autor=?                   │
 * │ GET      │ /api/libros/categoria/{id}           │ SELECT * FROM libros WHERE categoria_id=?            │
 * │ GET      │ /api/libros/buscar?titulo={t}        │ SELECT * FROM libros WHERE LOWER(titulo) LIKE ?      │
 * │ PUT      │ /api/libros/{id}?categoriaId={id}    │ UPDATE libros SET ... WHERE id=?                     │
 * │ DELETE   │ /api/libros/{id}                     │ DELETE FROM libros WHERE id=?                        │
 * └──────────┴──────────────────────────────────────┴──────────────────────────────────────────────────────┘
 */
@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    // ─── CREATE ───────────────────────────────────────────────────────────────
    // POST /api/libros?categoriaId=1
    // SQL → INSERT INTO libros (titulo, autor, "anio-publicacion", categoria_id) VALUES (?, ?, ?, ?);
    @PostMapping
    public ResponseEntity<Libro> crear(@RequestBody Libro libro,
                                       @RequestParam Long categoriaId) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(libroService.crear(libro, categoriaId));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    // GET /api/libros
    // SQL → SELECT * FROM libros JOIN categorias ON libros.categoria_id = categorias.id;
    @GetMapping
    public ResponseEntity<List<Libro>> obtenerTodos() {
        return ResponseEntity.ok(libroService.obtenerTodos());
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    // GET /api/libros/{id}
    // SQL → SELECT * FROM libros WHERE id = ?;
    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {
        return libroService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ─── READ BY AUTOR ────────────────────────────────────────────────────────
    // GET /api/libros/autor/{autor}
    // SQL → SELECT * FROM libros WHERE autor = ?;
    @GetMapping("/autor/{autor}")
    public ResponseEntity<List<Libro>> obtenerPorAutor(@PathVariable String autor) {
        return ResponseEntity.ok(libroService.obtenerPorAutor(autor));
    }

    // ─── READ BY CATEGORIA ────────────────────────────────────────────────────
    // GET /api/libros/categoria/{categoriaId}
    // SQL → SELECT * FROM libros WHERE categoria_id = ?;
    @GetMapping("/categoria/{categoriaId}")
    public ResponseEntity<List<Libro>> obtenerPorCategoria(@PathVariable Long categoriaId) {
        return ResponseEntity.ok(libroService.obtenerPorCategoria(categoriaId));
    }

    // ─── SEARCH BY TITULO ─────────────────────────────────────────────────────
    // GET /api/libros/buscar?titulo=java
    // SQL → SELECT * FROM libros WHERE LOWER(titulo) LIKE LOWER('%java%');
    @GetMapping("/buscar")
    public ResponseEntity<List<Libro>> buscarPorTitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(libroService.buscarPorTitulo(titulo));
    }

    // ─── UPDATE ───────────────────────────────────────────────────────────────
    // PUT /api/libros/{id}?categoriaId=2
    // SQL → UPDATE libros SET titulo=?, autor=?, "anio-publicacion"=?, categoria_id=? WHERE id=?;
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(@PathVariable Long id,
                                            @RequestBody Libro libro,
                                            @RequestParam Long categoriaId) {
        try {
            return ResponseEntity.ok(libroService.actualizar(id, libro, categoriaId));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────
    // DELETE /api/libros/{id}
    // SQL → DELETE FROM libros WHERE id = ?;
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            libroService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
