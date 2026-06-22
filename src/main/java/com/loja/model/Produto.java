package com.loja.model;

import jakarta.persistence.*;

@Entity
@Table(name = "productos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 200)
    private String nome;

    @Column(name = "precio", nullable = false)
    private Double preco;

    @Column(name = "stock", nullable = false)
    private Integer stock;

    @Column(name = "categoria", nullable = false, length = 100)
    private String categoria;

    // Construtor vazio (obrigatório para o Hibernate)
    public Produto() {}

    // Construtor com parâmetros
    public Produto(String nome, Double preco, Integer stock, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.stock = stock;
        this.categoria = categoria;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        return "Produto{id=" + id + ", nome='" + nome + "', preco=" + preco 
             + ", stock=" + stock + ", categoria='" + categoria + "'}";
    }
}