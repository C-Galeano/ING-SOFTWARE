package com.example.demo.CONTROLLER;

import com.example.demo.MODEL.Categoria;
import com.example.demo.SERVICE.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLADOR: CategoriaController
 * Expone endpoints REST para el CRUD de Categoria.
 */
@RestController
@RequestMapping("/api/categorias")
public class    CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    // ─── CREATE ───────────────────────────────────────────────────────────────
    // POST /api/categorias
    // SQL → INSERT INTO categorias (nombre, descripcion) VALUES (?, ?);
    @PostMapping
    public ResponseEntity<Categoria> crear(@RequestBody Categoria categoria) {
        Categoria nueva = categoriaService.crear(categoria);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    // GET /api/categorias
    // SQL → SELECT * FROM categorias;
    @GetMapping
    public ResponseEntity<List<Categoria>> obtenerTodas() {
        return ResponseEntity.ok(categoriaService.obtenerTodas());
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    // GET /api/categorias/{id}
    // SQL → SELECT * FROM categorias WHERE id = ?;
    @GetMapping("/{id}")
    public ResponseEntity<Categoria> obtenerPorId(@PathVariable Long id) {
        return categoriaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ─── READ BY NOMBRE ───────────────────────────────────────────────────────
    // GET /api/categorias/nombre/{nombre}
    // SQL → SELECT * FROM categorias WHERE nombre = ?;
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<Categoria> obtenerPorNombre(@PathVariable String nombre) {
        return categoriaService.obtenerPorNombre(nombre)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ─── UPDATE ───────────────────────────────────────────────────────────────
    // PUT /api/categorias/{id}
    // SQL → UPDATE categorias SET nombre=?, descripcion=? WHERE id=?;
    @PutMapping("/{id}")
    public ResponseEntity<Categoria> actualizar(@PathVariable Long id,
                                                @RequestBody Categoria categoria) {
        try {
            return ResponseEntity.ok(categoriaService.actualizar(id, categoria));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            categoriaService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
