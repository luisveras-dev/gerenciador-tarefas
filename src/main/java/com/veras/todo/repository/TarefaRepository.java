package com.veras.todo.repository;

import com.veras.todo.model.Tarefa;
import java.util.ArrayList;
import java.util.List;

public class TarefaRepository {
    // Simula o banco de dados em memória
    private List<Tarefa> bancoDeDados = new ArrayList<>();
    private int contadorId = 1;

    public void salvar(Tarefa tarefa) {
        tarefa.setId(contadorId++); // Lógica do Auto-Incremento
        bancoDeDados.add(tarefa);
    }

    public List<Tarefa> listarTodas() {
        return bancoDeDados;
    }

    public Tarefa buscarPorId(int id) {
        for (Tarefa t : bancoDeDados) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    public void remover(Tarefa tarefa) {
        bancoDeDados.remove(tarefa);
    }

    // O 'Atualizar' no Java em memória é feito alterando o objeto recuperado,
    // não precisa de um método específico no repositório se já temos o objeto.
}