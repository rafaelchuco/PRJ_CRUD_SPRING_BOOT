package com.tecsup.prj_crud_spring_boot.controladores;

import com.tecsup.prj_crud_spring_boot.modelo.entidades.Curso;
import com.tecsup.prj_crud_spring_boot.servicios.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/curso")
public class CursoController {

    @Autowired
    private CursoService servicio;

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("lista", servicio.listar());
        return "listarView";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("curso", new Curso());
        return "formView";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Curso curso) {
        if (servicio.buscar(curso.getCodigo()) == null) {
            servicio.insertar(curso);
        } else {
            servicio.actualizar(curso);
        }
        return "redirect:/curso/listar";
    }

    @GetMapping("/editar/{codigo}")
    public String editar(@PathVariable String codigo, Model model) {
        model.addAttribute("curso", servicio.buscar(codigo));
        return "formView";
    }

    @GetMapping("/eliminar/{codigo}")
    public String eliminar(@PathVariable String codigo) {
        servicio.eliminar(codigo);
        return "redirect:/curso/listar";
    }
}
