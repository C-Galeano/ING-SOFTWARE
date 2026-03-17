package com.example.demo.REPOSITORY;

import com.example.demo.MODEL.PerfilUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * REPOSITORIO: PerfilUsuarioRepository
 *
 * JPA → SQL generado internamente por Hibernate:
 *
 * findAll()        → SELECT * FROM "perfiles-usuario";
 * findById(id)     → SELECT * FROM "perfiles-usuario" WHERE id = ?;
 * save(perfil)     → INSERT INTO "perfiles-usuario" (documento, telefono, usuario_id) VALUES (?, ?, ?)
 *                    o UPDATE "perfiles-usuario" SET documento=?, telefono=?, usuario_id=? WHERE id=?;
 * deleteById(id)   → DELETE FROM "perfiles-usuario" WHERE id = ?;
 */
@Repository
public interface PerfilUsuarioRepository extends JpaRepository<PerfilUsuario, Long> {

    /**
     * Consulta derivada — buscar perfil por ID del usuario asociado:
     * SQL → SELECT * FROM "perfiles-usuario" WHERE usuario_id = ?;
     */
    Optional<PerfilUsuario> findByUsuarioId(Long usuarioId);

    /**
     * Consulta derivada — verificar si ya existe un perfil para ese usuario:
     * SQL → SELECT COUNT(*) FROM "perfiles-usuario" WHERE usuario_id = ?;
     */
    boolean existsByUsuarioId(Long usuarioId);

    /**
     * Consulta derivada — buscar perfil por documento:
     * SQL → SELECT * FROM "perfiles-usuario" WHERE documento = ?;
     */
    Optional<PerfilUsuario> findByDocumento(String documento);
}
