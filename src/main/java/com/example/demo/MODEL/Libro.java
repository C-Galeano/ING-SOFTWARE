package com.example.demo.MODEL;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;


@Entity
@Table(name= "Libros")

public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false,length = 120)
    private String titulo;

    @Column(nullable = false,length = 100)
    private String autor;

    @Column(name = "anio-publicacion", nullable = false)
    @JsonProperty("aniopublicacion")
    private int AnioPublicacion;

    // OPTIONAL - libros siempre deben tener una categoria
    // FETCH en tipo EAGER indica que cuando se carga un libro, tambien se carga la categoria

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "categoria_id", nullable = false)
    @JsonBackReference

    private Categoria categoria;

    public Libro() {
    }

    public Libro(long id, String titulo, String autor, int anioPublicacion, Categoria categoria) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        AnioPublicacion = anioPublicacion;
        this.categoria = categoria;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    @JsonProperty("aniopublicacion")
    public int getAnioPublicacion() {
        return AnioPublicacion;
    }

    @JsonProperty("aniopublicacion")
    public void setAnioPublicacion(int anioPublicacion) {
        AnioPublicacion = anioPublicacion;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", AnioPublicacion=" + AnioPublicacion +
                ", categoria=" + categoria +
                '}';
    }
}
