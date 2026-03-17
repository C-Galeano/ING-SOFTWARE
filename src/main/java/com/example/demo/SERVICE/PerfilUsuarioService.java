package com.example.demo.SERVICE;

import com.example.demo.MODEL.PerfilUsuario;
import com.example.demo.MODEL.Usuario;
import com.example.demo.REPOSITORY.PerfilUsuarioRepository;
import com.example.demo.REPOSITORY.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * SERVICIO: PerfilUsuarioService
 * Lógica de negocio para la entidad PerfilUsuario.
 * Relación OneToOne con Usuario → al guardar un PerfilUsuario,
 * se almacena usuario_id como FK en la tabla perfiles-usuario.
 */
@Service
public class PerfilUsuarioService {

    private final PerfilUsuarioRepository perfilRepository;
    private final UsuarioRepository usuarioRepository;

    public PerfilUsuarioService(PerfilUsuarioRepository perfilRepository,
                                UsuarioRepository usuarioRepository) {
        this.perfilRepository = perfilRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // ─── CREATE ───────────────────────────────────────────────────────────────
    /**
     * SQL → INSERT INTO "perfiles-usuario" (documento, telefono, usuario_id) VALUES (?, ?, ?);
     */
    public PerfilUsuario crear(PerfilUsuario perfil, Long usuarioId) {
        if (perfilRepository.existsByUsuarioId(usuarioId)) {
            throw new RuntimeException("El usuario con ID " + usuarioId + " ya tiene un perfil asignado.");
        }
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + usuarioId));
        perfil.setUsuario(usuario);
        return perfilRepository.save(perfil);
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM "perfiles-usuario";
     */
    public List<PerfilUsuario> obtenerTodos() {
        return perfilRepository.findAll();
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM "perfiles-usuario" WHERE id = ?;
     */
    public Optional<PerfilUsuario> obtenerPorId(Long id) {
        return perfilRepository.findById(id);
    }

    // ─── READ BY USUARIO ID ───────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM "perfiles-usuario" WHERE usuario_id = ?;
     */
    public Optional<PerfilUsuario> obtenerPorUsuario(Long usuarioId) {
        return perfilRepository.findByUsuarioId(usuarioId);
    }

    // ─── READ BY DOCUMENTO ────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM "perfiles-usuario" WHERE documento = ?;
     */
    public Optional<PerfilUsuario> obtenerPorDocumento(String documento) {
        return perfilRepository.findByDocumento(documento);
    }

    // ─── UPDATE ───────────────────────────────────────────────────────────────
    /**
     * SQL → UPDATE "perfiles-usuario" SET documento=?, telefono=? WHERE id=?;
     */
    public PerfilUsuario actualizar(Long id, PerfilUsuario datosNuevos) {
        PerfilUsuario existente = perfilRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Perfil no encontrado con ID: " + id));
        existente.setDocumento(datosNuevos.getDocumento());
        existente.setTelefono(datosNuevos.getTelefono());
        return perfilRepository.save(existente);
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────
    /**
     * SQL → DELETE FROM "perfiles-usuario" WHERE id = ?;
     */
    public void eliminar(Long id) {
        if (!perfilRepository.existsById(id)) {
            throw new RuntimeException("Perfil no encontrado con ID: " + id);
        }
        perfilRepository.deleteById(id);
    }
}
