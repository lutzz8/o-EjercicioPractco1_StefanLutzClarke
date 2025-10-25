/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopractico2.demo.controller;

/**
 *
 * @author Lutz8
 */

import ejerciciopractico2.demo.domain.Categoria;
import ejerciciopractico2.demo.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categorias")
@RequiredArgsConstructor

public class CategoriaController {
     private final CategoriaService service;

    // LISTAR + FORM CREAR
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("categorias", service.listar());
        model.addAttribute("categoria", new Categoria()); // para el form de creación
        return "categorias/lista"; // templates/categorias/lista.html
    }

    // CREAR
    @PostMapping
    public String crear(@ModelAttribute Categoria categoria, RedirectAttributes ra) {
        service.guardar(categoria);
        ra.addFlashAttribute("ok", "Categoría creada correctamente");
        return "redirect:/categorias";
    }

    // FORM EDITAR
    @GetMapping("/editar/{id}")
    public String formEditar(@PathVariable Long id, Model model, RedirectAttributes ra) {
        var cat = service.buscarPorId(id).orElse(null);
        if (cat == null) {
            ra.addFlashAttribute("err", "La categoría no existe");
            return "redirect:/categorias";
        }
        model.addAttribute("categoria", cat);
        return "categorias/editar"; // templates/categorias/editar.html
    }

    // ACTUALIZAR
    @PostMapping("/editar")
    public String actualizar(@ModelAttribute Categoria categoria, RedirectAttributes ra) {
        service.guardar(categoria);
        ra.addFlashAttribute("ok", "Categoría actualizada");
        return "redirect:/categorias";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        service.eliminar(id);
        ra.addFlashAttribute("ok", "Categoría eliminada");
        return "redirect:/categorias";
    }
}

