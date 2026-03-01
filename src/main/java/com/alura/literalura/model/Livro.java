package com.alura.literalura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;


    @ManyToOne
    private Autor autor;

    private String idioma;
    private Double numeroDownloads;

    public Livro() {}


    public Livro(DadosLivro dadosLivro) {
        this.titulo = dadosLivro.titulo();
        // Pegando apenas o primeiro idioma da lista, como pede o desafio
        this.idioma = dadosLivro.idiomas() != null && !dadosLivro.idiomas().isEmpty() ? dadosLivro.idiomas().get(0) : "Desconhecido";
        this.numeroDownloads = dadosLivro.numeroDownloads();
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }
    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
    public Double getNumeroDownloads() { return numeroDownloads; }
    public void setNumeroDownloads(Double numeroDownloads) { this.numeroDownloads = numeroDownloads; }

    @Override
    public String toString() {
        return "Título: " + titulo + " | Idioma: " + idioma + " | Downloads: " + numeroDownloads;
    }
}