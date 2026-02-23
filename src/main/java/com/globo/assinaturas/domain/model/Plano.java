package com.globo.assinaturas.domain.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "plano")
public class Plano {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private boolean ativo;

    protected Plano() {}

    private Plano(String nome, BigDecimal valor) {
        this.nome = nome;
        this.valor = valor;
        this.ativo = true;
    }

    public static Plano criar(String nome, BigDecimal valor) {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome é obrigatório para criar um Plano");
        }

        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor é obrigatório para criar um Plano");
        }

        return new Plano(nome, valor);
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public BigDecimal getValor() { return valor; }
    public boolean isAtivo() { return ativo; }
}
