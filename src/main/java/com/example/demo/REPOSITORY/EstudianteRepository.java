package com.example.demo.REPOSITORY;

import com.example.demo.MODEL.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * REPOSITORIO: EstudianteRepository
 *
 * JPA → SQL generado internamente por Hibernate:
 *
 * findAll()          → SELECT * FROM estudiantes;
 * findById(id)       → SELECT * FROM estudiantes WHERE id = ?;
 * save(estudiante)   → INSERT INTO estudiantes (nombre, correo) VALUES (?, ?)
 *                      o UPDATE estudiantes SET nombre=?, correo=? WHERE id=?;
 * deleteById(id)     → DELETE FROM estudiantes WHERE id = ?;
 *
 * Relación ManyToMany (tabla intermedia):
 * Al hacer save() con cursos asignados:
 *   INSERT INTO estudiante_curso (estudiante_id, curso_id) VALUES (?, ?);
 * Al eliminar un estudiante:
 *   DELETE FROM estudiante_curso WHERE estudiante_id = ?;
 *   DELETE FROM estudiantes WHERE id = ?;
 */
@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {



    @Query("SELECT e FROM Estudiante e JOIN e.cursos c WHERE c.id = :cursoId")
    List<Estudiante> findByCursoId(@Param("cursoId") Long cursoId);

    /**
     * Consulta derivada — buscar por nombre (parcial):

     */
    List<Estudiante> findByNombreContainingIgnoreCase(String nombre);
}
