package com.tecsup.prj_crud_spring_boot.servicios;

import com.tecsup.prj_crud_spring_boot.modelo.entidades.Alumno;
import java.util.List;

public interface AlumnoService {
    List<Alumno> listar();
    Alumno buscar(String codigo);
    void insertar(Alumno alumno);
    void actualizar(Alumno alumno);
    void eliminar(String codigo);
}
