package com.example.demo.REPOSITORY;

import com.example.demo.MODEL.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {


    List<Curso> findByCreditosGreaterThan(int creditos);


    @Query("SELECT c FROM Curso c JOIN c.estudiantes e WHERE e.id = :estudianteId")
    List<Curso> findByEstudianteId(@Param("estudianteId") Long estudianteId);

    List<Curso> findByNombreContainingIgnoreCase(String nombre);
}
