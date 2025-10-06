package com.tecsup.prj_crud_spring_boot.servicios;

import com.tecsup.prj_crud_spring_boot.modelo.entidades.Curso;
import java.util.List;

public interface CursoService {
    List<Curso> listar();
    Curso buscar(String codigo);
    void insertar(Curso curso);
    void actualizar(Curso curso);
    void eliminar(String codigo);
}
