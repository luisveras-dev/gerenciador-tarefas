package com.veras.todo.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Tarefa {
    // Atributos privados (Encapsulamento)
    private Integer id;
    private String titulo;
    private String descricao;
    private LocalDate dataConclusao;

    // Construtor
    public Tarefa(String titulo, String descricao, LocalDate dataConclusao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataConclusao = dataConclusao;
    }

    // Getters e Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public LocalDate getDataConclusao() { return dataConclusao; }
    public void setDataConclusao(LocalDate dataConclusao) { this.dataConclusao = dataConclusao; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "ID: " + id + " | Título: " + titulo + " | Descrição: " + descricao + " | Data: " + dataConclusao.format(fmt);
    }
}