package com.example.demo.SERVICE;

import com.example.demo.MODEL.Curso;
import com.example.demo.MODEL.Estudiante;
import com.example.demo.REPOSITORY.CursoRepository;
import com.example.demo.REPOSITORY.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * SERVICIO: EstudianteService
 * Lógica de negocio para la entidad Estudiante.
 * Relación ManyToMany con Curso → tabla intermedia "estudiante_curso".
 */
@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;
    private final CursoRepository cursoRepository;

    public EstudianteService(EstudianteRepository estudianteRepository, CursoRepository cursoRepository) {
        this.estudianteRepository = estudianteRepository;
        this.cursoRepository = cursoRepository;
    }

    // ─── CREATE ───────────────────────────────────────────────────────────────
    /**
     * SQL → INSERT INTO estudiantes (nombre, correo) VALUES (?, ?);
     */
    public Estudiante crear(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM estudiantes;
     */
    public List<Estudiante> obtenerTodos() {
        return estudianteRepository.findAll();
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM estudiantes WHERE id = ?;
     */
    public Optional<Estudiante> obtenerPorId(Long id) {
        return estudianteRepository.findById(id);
    }

    // ─── READ BY NOMBRE ───────────────────────────────────────────────────────
    /**
     * SQL → SELECT * FROM estudiantes WHERE nombre ILIKE '%?%';
     */
    public List<Estudiante> buscarPorNombre(String nombre) {
        return estudianteRepository.findByNombreContainingIgnoreCase(nombre);
    }

    // ─── READ BY CURSO ────────────────────────────────────────────────────────
    /**
     * SQL → SELECT e.* FROM estudiantes e
     *        JOIN estudiante_curso ec ON e.id = ec.estudiante_id
     *        WHERE ec.curso_id = ?;
     */
    public List<Estudiante> obtenerPorCurso(Long cursoId) {
        return estudianteRepository.findByCursoId(cursoId);
    }

    // ─── UPDATE ───────────────────────────────────────────────────────────────
    /**
     * SQL → UPDATE estudiantes SET nombre=?, correo=? WHERE id=?;
     */
    public Estudiante actualizar(Long id, Estudiante datosNuevos) {
        Estudiante existente = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));
        existente.setNombre(datosNuevos.getNombre());
        existente.setCorreo(datosNuevos.getCorreo());
        return estudianteRepository.save(existente);
    }

    // ─── INSCRIBIR EN CURSO ───────────────────────────────────────────────────
    /**
     * SQL → INSERT INTO estudiante_curso (estudiante_id, curso_id) VALUES (?, ?);
     */
    public Estudiante inscribirEnCurso(Long estudianteId, Long cursoId) {
        Estudiante estudiante = estudianteRepository.findById(estudianteId)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + estudianteId));
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con ID: " + cursoId));
        estudiante.getCursos().add(curso);
        return estudianteRepository.save(estudiante);
    }

    // ─── DESINSCRIBIR DE CURSO ────────────────────────────────────────────────
    /**
     * SQL → DELETE FROM estudiante_curso WHERE estudiante_id=? AND curso_id=?;
     */
    public Estudiante desinscribirDeCurso(Long estudianteId, Long cursoId) {
        Estudiante estudiante = estudianteRepository.findById(estudianteId)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + estudianteId));
        estudiante.getCursos().removeIf(c -> c.getId().equals(cursoId));
        return estudianteRepository.save(estudiante);
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────
    /**
     * SQL → DELETE FROM estudiante_curso WHERE estudiante_id = ?;
     *       DELETE FROM estudiantes WHERE id = ?;
     */
    public void eliminar(Long id) {
        if (!estudianteRepository.existsById(id)) {
            throw new RuntimeException("Estudiante no encontrado con ID: " + id);
        }
        estudianteRepository.deleteById(id);
    }
}
