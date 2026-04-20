package br.com.backendjava.model;

import io.quarkus.arc.All;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;


@Entity
public class Produto {
    @Id
    @GeneratedValue
    private Long id;

    private String nome;
    private String descricao;
    private Long unidades;

    public Long getId() { return id; }

    public String getNome() { return nome; }

    public String getDescricao() { return descricao; }

    public Long getUnidades() { return unidades; }

    public Produto() {}

    public Produto(String nome, String descricao, Long unidades) {
        this.nome = nome;
        this.descricao = descricao;
        this.unidades = unidades;
    }
}
