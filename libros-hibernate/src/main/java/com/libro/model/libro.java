package com.libro.model;


import jakarta.persistence.*;

@Entity
@Table(name = "libros")

public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", nullable = false, length = 200)
    private String titulo;

    @Column(name = "autor", nullable = false, length = 200)
    private String autor;

    @Column(name = "isbn", nullable = false)
    private Integer isbn;

    @Column(name = "anio_publicacion", nullable = false, length = 100)
    private String anio_publicacion;
    
    @Column(name = "genero", nullable = false, length = 100)
    private String genero;
    
    @Column(name = "disponible", nullable = false, length = 100)
    private String disponible;

    public Libro(String titulo, String autor , Integer isbn, String genero, String disponible) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.genero = genero;
        this.disponible = disponible;
    }

    public Long getId() { return id; }
    public String getTitulo) { return titulo; }
    public void settitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public Integer getIsbn() { return isbn; }
    public void setIsbn(Integer isbn) { this.isbn = isbn; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public String getDisponible() { return disponible; }
    public void setDisponible(String disponible) { this.disponible = disponible; }
    

    @Override
    public String toString() {
        return "Libro{id=" + id + ", titulo='" + titulo + "', autor=" + autor
             + ", isbn=" + isbn + ", genero='" + genero + "', disponible='" + disponible + "' }";
    }
}
