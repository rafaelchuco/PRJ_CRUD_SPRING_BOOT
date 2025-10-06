package com.tecsup.prj_crud_spring_boot.modelo.daos;

import com.tecsup.prj_crud_spring_boot.modelo.entidades.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, String> {
    // Los métodos CRUD básicos son heredados de JpaRepository
    // save(), findAll(), findById(), deleteById(), etc.
}
