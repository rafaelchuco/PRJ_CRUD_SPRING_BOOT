package com.tecsup.prj_crud_spring_boot.modelo.daos;

import com.tecsup.prj_crud_spring_boot.modelo.entidades.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.stereotype.Repository;

@Repository
public interface CursoRepository extends JpaRepository<Curso, String> {

    @Procedure(name = "Curso.insertar")
    void insertar(String cod, String nom, int cre);

    @Procedure(name = "Curso.actualizar")
    void actualizar(String cod, String nom, int cre);

    @Procedure(name = "Curso.eliminar")
    void eliminar(String cod);
}
