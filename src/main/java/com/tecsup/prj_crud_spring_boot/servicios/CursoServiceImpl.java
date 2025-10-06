package com.tecsup.prj_crud_spring_boot.servicios;

import com.tecsup.prj_crud_spring_boot.modelo.daos.CursoRepository;
import com.tecsup.prj_crud_spring_boot.modelo.entidades.Curso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CursoServiceImpl implements CursoService {

    @Autowired
    private CursoRepository repo;

    @Override
    public List<Curso> listar() {
        return repo.findAll();
    }

    @Override
    public Curso buscar(String codigo) {
        return repo.findById(codigo).orElse(null);
    }

    @Override
    public void insertar(Curso curso) {
        repo.insertar(curso.getCodigo(), curso.getNombre(), curso.getCreditos());
    }

    @Override
    public void actualizar(Curso curso) {
        repo.actualizar(curso.getCodigo(), curso.getNombre(), curso.getCreditos());
    }

    @Override
    public void eliminar(String codigo) {
        repo.eliminar(codigo);
    }
}
