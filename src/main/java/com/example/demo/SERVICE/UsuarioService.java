package com.example.demo.SERVICE;

import com.example.demo.MODEL.Usuario;
import com.example.demo.REPOSITORY.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // ─── CREATE ───────────────────────────────────────────────────────────────
    /**
     * SQL → INSERT INTO usuarios (nombre, correo) VALUES (?, ?);
     */
    public Usuario crear(Usuario usuario) {
        if (usuarioRepository.existsByCorreo(usuario.getCorreo())) {
            throw new RuntimeException("Ya existe un usuario con el correo: " + usuario.getCorreo());
        }
        return usuarioRepository.save(usuario);
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM usuarios;
     */
    public List<Usuario> obtenerTodos() {
        return usuarioRepository.findAll();
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM usuarios WHERE id = ?;
     */
    public Optional<Usuario> obtenerPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    // ─── READ BY CORREO ───────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM usuarios WHERE correo = ?;
     */
    public Optional<Usuario> obtenerPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo);
    }

    // ─── UPDATE ───────────────────────────────────────────────────────────────
    /**
     * SQL → UPDATE usuarios SET nombre=?, correo=? WHERE id=?;
     */
    public Usuario actualizar(Long id, Usuario datosNuevos) {
        Usuario existente = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
        existente.setNombre(datosNuevos.getNombre());
        existente.setCorreo(datosNuevos.getCorreo());
        return usuarioRepository.save(existente);
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────

    public void eliminar(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuario no encontrado con ID: " + id);
        }
        usuarioRepository.deleteById(id);
    }
}
