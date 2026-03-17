package com.example.demo.SERVICE;

import com.example.demo.MODEL.Curso;
import com.example.demo.REPOSITORY.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * SERVICIO: CursoService
 * Lógica de negocio para la entidad Curso.
 * Relación ManyToMany con Estudiante → tabla intermedia "estudiante_curso".
 * La relación está mapeada desde Estudiante (dueño del JoinTable),
 * por eso Curso usa mappedBy = "cursos".
 */
@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    // ─── CREATE ───────────────────────────────────────────────────────────────
    /**
     * SQL → INSERT INTO cursos (nombre, creditos) VALUES (?, ?);
     */
    public Curso crear(Curso curso) {
        return cursoRepository.save(curso);
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM cursos;
     */
    public List<Curso> obtenerTodos() {
        return cursoRepository.findAll();
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM cursos WHERE id = ?;
     */
    public Optional<Curso> obtenerPorId(Long id) {
        return cursoRepository.findById(id);
    }

    // ─── READ BY NOMBRE ───────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM cursos WHERE nombre ILIKE '%?%';
     */
    public List<Curso> buscarPorNombre(String nombre) {
        return cursoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    // ─── READ BY ESTUDIANTE ───────────────────────────────────────────────────
    /**
     * SQL → SELECT c.* FROM cursos c
     *        JOIN estudiante_curso ec ON c.id = ec.curso_id
     *        WHERE ec.estudiante_id = ?;
     */
    public List<Curso> obtenerPorEstudiante(Long estudianteId) {
        return cursoRepository.findByEstudianteId(estudianteId);
    }

    // ─── UPDATE ───────────────────────────────────────────────────────────────
    /**
     * SQL → UPDATE cursos SET nombre=?, creditos=? WHERE id=?;
     */
    public Curso actualizar(Long id, Curso datosNuevos) {
        Curso existente = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + id));
        existente.setNombre(datosNuevos.getNombre());
        existente.setCreditos(datosNuevos.getCreditos());
        return cursoRepository.save(existente);
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────

    public void eliminar(Long id) {
        if (!cursoRepository.existsById(id)) {
            throw new RuntimeException("Curso no encontrado con ID: " + id);
        }
        cursoRepository.deleteById(id);
    }
}
