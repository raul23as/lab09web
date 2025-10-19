package com.tecsup.prj_crud_spring_boot_mongodb.servicios;

import com.tecsup.prj_crud_spring_boot_mongodb.modelo.documents.Curso;

import java.util.List;

public interface CursoService {

    public List<Curso> listar();
    public void grabar(Curso curso);
    public Curso buscar(String id);
    public void eliminar(String id);
}
