package com.veras.todo.service;

import com.veras.todo.model.Tarefa;
import com.veras.todo.repository.TarefaRepository;
import java.time.LocalDate;
import java.util.List;

public class TarefaService {

    private TarefaRepository repository = new TarefaRepository();

    public void cadastrarTarefa(String titulo, String descricao, LocalDate data) {
        Tarefa novaTarefa = new Tarefa(titulo, descricao, data);
        repository.salvar(novaTarefa);
    }

    public List<Tarefa> listarTarefas() {
        return repository.listarTodas();
    }

    public boolean atualizarTarefa(int id, String novoTitulo, String novaDescricao, LocalDate novaData) {
        Tarefa tarefa = repository.buscarPorId(id);
        if (tarefa != null) {
            tarefa.setTitulo(novoTitulo);
            tarefa.setDescricao(novaDescricao);
            tarefa.setDataConclusao(novaData);
            return true;
        }
        return false;
    }

    public boolean excluirTarefa(int id) {
        Tarefa tarefa = repository.buscarPorId(id);
        if (tarefa != null) {
            repository.remover(tarefa);
            return true;
        }
        return false;
    }
}