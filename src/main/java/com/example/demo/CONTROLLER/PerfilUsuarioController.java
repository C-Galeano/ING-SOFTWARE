package com.example.demo.CONTROLLER;

import com.example.demo.MODEL.PerfilUsuario;
import com.example.demo.SERVICE.PerfilUsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLADOR: PerfilUsuarioController
 * Expone endpoints REST para el CRUD de PerfilUsuario.
 * Base URL: /api/perfiles
 *
 * ┌──────────┬────────────────────────────────────┬────────────────────────────────────────────────────────┐
 * │ Método   │ Endpoint                           │ SQL ejecutado                                          │
 * ├──────────┼────────────────────────────────────┼────────────────────────────────────────────────────────┤
 * │ POST     │ /api/perfiles?usuarioId={id}        │ INSERT INTO "perfiles-usuario" (...)                   │
 * │ GET      │ /api/perfiles                      │ SELECT * FROM "perfiles-usuario"                       │
 * │ GET      │ /api/perfiles/{id}                 │ SELECT * FROM "perfiles-usuario" WHERE id=?            │
 * │ GET      │ /api/perfiles/usuario/{usuarioId}  │ SELECT * FROM "perfiles-usuario" WHERE usuario_id=?    │
 * │ GET      │ /api/perfiles/documento/{doc}      │ SELECT * FROM "perfiles-usuario" WHERE documento=?     │
 * │ PUT      │ /api/perfiles/{id}                 │ UPDATE "perfiles-usuario" SET ... WHERE id=?           │
 * │ DELETE   │ /api/perfiles/{id}                 │ DELETE FROM "perfiles-usuario" WHERE id=?              │
 * └──────────┴────────────────────────────────────┴────────────────────────────────────────────────────────┘
 */
@RestController
@RequestMapping("/api/perfiles")
public class PerfilUsuarioController {

    private final PerfilUsuarioService perfilService;

    public PerfilUsuarioController(PerfilUsuarioService perfilService) {
        this.perfilService = perfilService;
    }

    // ─── CREATE ───────────────────────────────────────────────────────────────
    // POST /api/perfiles?usuarioId=1
    // SQL → INSERT INTO "perfiles-usuario" (documento, telefono, usuario_id) VALUES (?, ?, ?);
    @PostMapping
    public ResponseEntity<PerfilUsuario> crear(@RequestBody PerfilUsuario perfil,
                                               @RequestParam Long usuarioId) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(perfilService.crear(perfil, usuarioId));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    // GET /api/perfiles
    // SQL → SELECT * FROM "perfiles-usuario";
    @GetMapping
    public ResponseEntity<List<PerfilUsuario>> obtenerTodos() {
        return ResponseEntity.ok(perfilService.obtenerTodos());
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    // GET /api/perfiles/{id}
    // SQL → SELECT * FROM "perfiles-usuario" WHERE id = ?;
    @GetMapping("/{id}")
    public ResponseEntity<PerfilUsuario> obtenerPorId(@PathVariable Long id) {
        return perfilService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ─── READ BY USUARIO ──────────────────────────────────────────────────────
    // GET /api/perfiles/usuario/{usuarioId}
    // SQL → SELECT * FROM "perfiles-usuario" WHERE usuario_id = ?;
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<PerfilUsuario> obtenerPorUsuario(@PathVariable Long usuarioId) {
        return perfilService.obtenerPorUsuario(usuarioId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ─── READ BY DOCUMENTO ────────────────────────────────────────────────────
    // GET /api/perfiles/documento/{documento}
    // SQL → SELECT * FROM "perfiles-usuario" WHERE documento = ?;
    @GetMapping("/documento/{documento}")
    public ResponseEntity<PerfilUsuario> obtenerPorDocumento(@PathVariable String documento) {
        return perfilService.obtenerPorDocumento(documento)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ─── UPDATE ───────────────────────────────────────────────────────────────
    // PUT /api/perfiles/{id}
    // SQL → UPDATE "perfiles-usuario" SET documento=?, telefono=? WHERE id=?;
    @PutMapping("/{id}")
    public ResponseEntity<PerfilUsuario> actualizar(@PathVariable Long id,
                                                    @RequestBody PerfilUsuario perfil) {
        try {
            return ResponseEntity.ok(perfilService.actualizar(id, perfil));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────
    // DELETE /api/perfiles/{id}
    // SQL → DELETE FROM "perfiles-usuario" WHERE id = ?;
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            perfilService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
