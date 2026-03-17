package com.example.demo.CONTROLLER;

import com.example.demo.MODEL.Usuario;
import com.example.demo.SERVICE.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLADOR: UsuarioController
 * Expone endpoints REST para el CRUD de Usuario.
 * Base URL: /api/usuarios
 *
 * ┌──────────┬────────────────────────────────┬────────────────────────────────────────────┐
 * │ Método   │ Endpoint                       │ SQL ejecutado                              │
 * ├──────────┼────────────────────────────────┼────────────────────────────────────────────┤
 * │ POST     │ /api/usuarios                  │ INSERT INTO usuarios (...)                 │
 * │ GET      │ /api/usuarios                  │ SELECT * FROM usuarios                     │
 * │ GET      │ /api/usuarios/{id}             │ SELECT * FROM usuarios WHERE id=?          │
 * │ GET      │ /api/usuarios/correo/{correo}  │ SELECT * FROM usuarios WHERE correo=?      │
 * │ PUT      │ /api/usuarios/{id}             │ UPDATE usuarios SET ... WHERE id=?         │
 * │ DELETE   │ /api/usuarios/{id}             │ DELETE FROM usuarios WHERE id=?            │
 * └──────────┴────────────────────────────────┴────────────────────────────────────────────┘
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // ─── CREATE ───────────────────────────────────────────────────────────────
    // POST /api/usuarios
    // SQL → INSERT INTO usuarios (nombre, correo) VALUES (?, ?);
    @PostMapping
    public ResponseEntity<Usuario> crear(@RequestBody Usuario usuario) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(usuarioService.crear(usuario));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    // GET /api/usuarios
    // SQL → SELECT * FROM usuarios;
    @GetMapping
    public ResponseEntity<List<Usuario>> obtenerTodos() {
        return ResponseEntity.ok(usuarioService.obtenerTodos());
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    // GET /api/usuarios/{id}
    // SQL → SELECT * FROM usuarios WHERE id = ?;
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerPorId(@PathVariable Long id) {
        return usuarioService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ─── READ BY CORREO ───────────────────────────────────────────────────────
    // GET /api/usuarios/correo/{correo}
    // SQL → SELECT * FROM usuarios WHERE correo = ?;
    @GetMapping("/correo/{correo}")
    public ResponseEntity<Usuario> obtenerPorCorreo(@PathVariable String correo) {
        return usuarioService.obtenerPorCorreo(correo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ─── UPDATE ───────────────────────────────────────────────────────────────
    // PUT /api/usuarios/{id}
    // SQL → UPDATE usuarios SET nombre=?, correo=? WHERE id=?;
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizar(@PathVariable Long id,
                                              @RequestBody Usuario usuario) {
        try {
            return ResponseEntity.ok(usuarioService.actualizar(id, usuario));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────
    // DELETE /api/usuarios/{id}
    // SQL → DELETE FROM "perfiles-usuario" WHERE usuario_id=? (cascade)
    //       DELETE FROM usuarios WHERE id=?;
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            usuarioService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
