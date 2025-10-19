package com.tecsup.prj_crud_spring_boot_mongodb.controladores;

import com.tecsup.prj_crud_spring_boot_mongodb.modelo.documents.Curso;
import com.tecsup.prj_crud_spring_boot_mongodb.servicios.CursoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import java.util.Map;

@Controller
@SessionAttributes("curso")
public class CursoController {

    @Autowired
    private CursoService servicio;

    @RequestMapping(value = "/listar", method = RequestMethod.GET)
    public String listar(ModelMap model) {
        model.addAttribute("titulo", "Listado de curso CJAVA");
        model.addAttribute("cursos", servicio.listar());
        return "listarView";
    }

    // GET para mostrar el formulario vacío (CREAR)
    @RequestMapping(value = "/form", method = RequestMethod.GET)
    public String crear(Map<String, Object> model) {
        Curso curso = new Curso();
        model.put("curso", curso);
        model.put("titulo", "Formulario de Curso");
        return "formView";
    }

    // GET para editar un curso existente
    @RequestMapping(value = "/form/{id}", method = RequestMethod.GET)
    public String editar(@PathVariable(value = "id") String id, Map<String, Object> model) {
        Curso curso = null;

        if(id != null && !id.isEmpty()) {
            curso = servicio.buscar(id);
            if(curso == null) {
                return "redirect:/listar";
            }
        } else {
            return "redirect:/listar";
        }

        model.put("curso", curso);
        model.put("titulo", "Editar Curso");
        return "formView";
    }

    // POST para guardar (crear o actualizar)
    @RequestMapping(value = "/form", method = RequestMethod.POST)
    public String guardar(@Valid Curso curso, BindingResult result, Model model, SessionStatus status) {
        if(result.hasErrors()) {
            model.addAttribute("titulo", "Formulario de Curso");
            return "formView";
        }

        servicio.grabar(curso);
        status.setComplete();
        return "redirect:/listar";
    }

    @RequestMapping(value = "/eliminar/{id}", method = RequestMethod.GET)
    public String eliminar(@PathVariable(value = "id") String id) {
        if(id != null && !id.isEmpty()) {
            servicio.eliminar(id);
        }
        return "redirect:/listar";
    }
}