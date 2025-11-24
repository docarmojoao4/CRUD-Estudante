package com.example.crudcurso.repositorio;

import com.example.crudcurso.model.Estudante;

import java.util.List;

public interface EstudanteRepositorio {
    public Estudante porId(long id);

    public List <Estudante> buscarTodos();

    public void inserir (Estudante estudante);

    public void apagar (long id);

    public void editar(Estudante estudante, long id);
}
