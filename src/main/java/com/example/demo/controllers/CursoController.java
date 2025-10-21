package com.example.demo.controllers;

import com.example.demo.models.Curso;
import com.example.demo.services.CursoService;
import com.example.demo.view.CursoPdfView;
import com.example.demo.view.CursoXlsView;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("titulo", "Listado de Cursos");
        model.addAttribute("cursos", cursoService.findAll());
        return "listar";
    }

    @GetMapping("/form")
    public String crear(Model model) {
        Curso curso = new Curso();
        model.addAttribute("curso", curso);
        model.addAttribute("titulo", "Formulario de Curso");
        return "form";
    }

    @PostMapping("/form")
    public String guardar(@Valid Curso curso, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("titulo", "Formulario de Curso");
            return "form";
        }
        cursoService.save(curso);
        return "redirect:/cursos/listar";
    }

    @GetMapping("/form/{id}")
    public String editar(@PathVariable(value = "id") int id, Model model) {
        Curso curso = null;
        if (id > 0) {
            curso = cursoService.findById(id);
        } else {
            return "redirect:/cursos/listar";
        }
        model.addAttribute("curso", curso);
        model.addAttribute("titulo", "Editar Curso");
        return "form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable(value = "id") int id) {
        if (id > 0) {
            cursoService.delete(id);
        }
        return "redirect:/cursos/listar";
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable(value = "id") int id, Model model) {
        Curso curso = cursoService.findById(id);
        model.addAttribute("curso", curso);
        model.addAttribute("titulo", "Detalle del curso: " + curso.getNombre());
        return "ver";
    }

    @GetMapping("/listar/pdf")
    public ModelAndView cursosListadoPdf() {
        return new ModelAndView(new CursoPdfView(), "cursos", cursoService.findAll());
    }

    @GetMapping("/listar/xls")
    public ModelAndView cursosListadoXls() {
        return new ModelAndView(new CursoXlsView(), "cursos", cursoService.findAll());
    }
}