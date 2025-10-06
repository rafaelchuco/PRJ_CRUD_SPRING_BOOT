package com.tecsup.prj_crud_spring_boot.controladores;

import com.tecsup.prj_crud_spring_boot.modelo.entidades.Alumno;
import com.tecsup.prj_crud_spring_boot.servicios.AlumnoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/alumno")
public class AlumnoController {

    @Autowired
    private AlumnoService servicio;

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("lista", servicio.listar());
        return "listarAlumnoView";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("alumno", new Alumno());
        return "formAlumnoView";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Alumno alumno) {
        if (servicio.buscar(alumno.getCodigo()) == null) {
            servicio.insertar(alumno);
        } else {
            servicio.actualizar(alumno);
        }
        return "redirect:/alumno/listar";
    }

    @GetMapping("/editar/{codigo}")
    public String editar(@PathVariable String codigo, Model model) {
        model.addAttribute("alumno", servicio.buscar(codigo));
        return "formAlumnoView";
    }

    @GetMapping("/eliminar/{codigo}")
    public String eliminar(@PathVariable String codigo) {
        servicio.eliminar(codigo);
        return "redirect:/alumno/listar";
    }
}
