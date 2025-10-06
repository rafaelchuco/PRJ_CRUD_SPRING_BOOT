package com.tecsup.prj_crud_spring_boot.servicios;

import com.tecsup.prj_crud_spring_boot.modelo.daos.AlumnoRepository;
import com.tecsup.prj_crud_spring_boot.modelo.entidades.Alumno;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AlumnoServiceImpl implements AlumnoService {

    @Autowired
    private AlumnoRepository repo;

    @Override
    public List<Alumno> listar() {
        return repo.findAll();
    }

    @Override
    public Alumno buscar(String codigo) {
        return repo.findById(codigo).orElse(null);
    }

    @Override
    public void insertar(Alumno alumno) {
        repo.save(alumno);
    }

    @Override
    public void actualizar(Alumno alumno) {
        repo.save(alumno);
    }

    @Override
    public void eliminar(String codigo) {
        repo.deleteById(codigo);
    }
}
