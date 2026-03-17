package com.example.demo.CONTROLLER;

import com.example.demo.MODEL.Estudiante;
import com.example.demo.SERVICE.EstudianteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    // ─── CREATE ───────────────────────────────────────────────────────────────
    // POST /api/estudiantes
    // SQL → INSERT INTO estudiantes (nombre, correo) VALUES (?, ?);
    @PostMapping
    public ResponseEntity<Estudiante> crear(@RequestBody Estudiante estudiante) {
        return ResponseEntity.status(HttpStatus.CREATED).body(estudianteService.crear(estudiante));
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    // GET /api/estudiantes
    // SQL → SELECT * FROM estudiantes;
    @GetMapping
    public ResponseEntity<List<Estudiante>> obtenerTodos() {
        return ResponseEntity.ok(estudianteService.obtenerTodos());
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    // GET /api/estudiantes/{id}
    // SQL → SELECT * FROM estudiantes WHERE id = ?;
    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerPorId(@PathVariable Long id) {
        return estudianteService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ─── SEARCH BY NOMBRE ─────────────────────────────────────────────────────
    // GET /api/estudiantes/buscar?nombre=carlos
    // SQL → SELECT * FROM estudiantes WHERE nombre ILIKE '%carlos%';
    @GetMapping("/buscar")
    public ResponseEntity<List<Estudiante>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(estudianteService.buscarPorNombre(nombre));
    }

    // ─── READ BY CURSO ────────────────────────────────────────────────────────
    // GET /api/estudiantes/curso/{cursoId}
    // SQL → SELECT e.* FROM estudiantes e JOIN estudiante_curso ec ON e.id=ec.estudiante_id WHERE ec.curso_id=?;
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<Estudiante>> obtenerPorCurso(@PathVariable Long cursoId) {
        return ResponseEntity.ok(estudianteService.obtenerPorCurso(cursoId));
    }

    // ─── INSCRIBIR EN CURSO ───────────────────────────────────────────────────
    // POST /api/estudiantes/{id}/cursos/{cursoId}
    // SQL → INSERT INTO estudiante_curso (estudiante_id, curso_id) VALUES (?, ?);
    @PostMapping("/{id}/cursos/{cursoId}")
    public ResponseEntity<Estudiante> inscribir(@PathVariable Long id,
                                                @PathVariable Long cursoId) {
        try {
            return ResponseEntity.ok(estudianteService.inscribirEnCurso(id, cursoId));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ─── DESINSCRIBIR DE CURSO ────────────────────────────────────────────────
    // DELETE /api/estudiantes/{id}/cursos/{cursoId}
    // SQL → DELETE FROM estudiante_curso WHERE estudiante_id=? AND curso_id=?;
    @DeleteMapping("/{id}/cursos/{cursoId}")
    public ResponseEntity<Estudiante> desinscribir(@PathVariable Long id,
                                                   @PathVariable Long cursoId) {
        try {
            return ResponseEntity.ok(estudianteService.desinscribirDeCurso(id, cursoId));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ─── UPDATE ───────────────────────────────────────────────────────────────
    // PUT /api/estudiantes/{id}
    // SQL → UPDATE estudiantes SET nombre=?, correo=? WHERE id=?;
    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(@PathVariable Long id,
                                                 @RequestBody Estudiante estudiante) {
        try {
            return ResponseEntity.ok(estudianteService.actualizar(id, estudiante));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ─── DELETE ──────────────────────────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            estudianteService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
