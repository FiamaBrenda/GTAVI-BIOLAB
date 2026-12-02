package com.vi.gta.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

//@Entity
public class Personagem {
//@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nome;
    private String categoria;
    private String imagem;
    private String apelido;
    private String descricao;

    public Personagem(){}

    public Personagem(String nome, String categoria, String imagem, String apelido, String descricao) {
        this.nome = nome;
        this.categoria = categoria;
        this.imagem = imagem;
        this.apelido = apelido;
        this.descricao = descricao;
    }

    public Personagem(int id, String nome, String categoria, String imagem, String apelido, String descricao) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.imagem = imagem;
        this.apelido = apelido;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public String getApelido() {
        return apelido;
    }

    public void setApelido(String apelido) {
        this.apelido = apelido;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
