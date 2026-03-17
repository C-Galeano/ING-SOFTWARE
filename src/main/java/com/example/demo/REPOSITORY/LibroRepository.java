package com.example.demo.REPOSITORY;

import com.example.demo.MODEL.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {

    /**
     * Consulta derivada — buscar por autor:
     * SQL → SELECT * FROM libros WHERE autor = ?;
     */
    List<Libro> findByAutor(String autor);

    /**
     * Consulta derivada — buscar por categoría:
     * SQL → SELECT * FROM libros WHERE categoria_id = ?;
     */
    List<Libro> findByCategoriaId(Long categoriaId);

    /**
     * Consulta JPQL personalizada — buscar por título (parcial, sin importar mayúsculas):
     * SQL → SELECT * FROM libros WHERE LOWER(titulo) LIKE LOWER('%?%');
     */
    @Query("SELECT l FROM Libro l WHERE LOWER(l.titulo) LIKE LOWER(CONCAT('%', :titulo, '%'))")
    List<Libro> buscarPorTitulo(@Param("titulo") String titulo);

    /**
     * Consulta derivada — libros publicados desde un año:
     * SQL → SELECT * FROM libros WHERE "anio-publicacion" >= ?;
     */
    List<Libro> findByAnioPublicacionGreaterThanEqual(int anio);
}
