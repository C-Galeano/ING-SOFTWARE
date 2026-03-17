package com.example.demo.REPOSITORY;

import com.example.demo.MODEL.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    /**
     * Consulta derivada por nombre:
     */
    Optional<Categoria> findByNombre(String nombre);

    /**
     * Consulta derivada — verificar existencia por nombre:
     */
    boolean existsByNombre(String nombre);
}
