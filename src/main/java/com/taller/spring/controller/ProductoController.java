package com.taller.spring.controller;

import com.taller.spring.entity.Producto;
import com.taller.spring.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador que maneja las peticiones HTTP para el CRUD de productos.
 * Utiliza Thymeleaf para renderizar las vistas HTML.
 */
@Controller
public class ProductoController {

    private final ProductoService productoService;

    @Autowired
    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    /**
     * Muestra la lista de todos los productos y mide el tiempo de consulta.
     */
    @GetMapping("/")
    public String listarProductos(Model model) {
        long inicio = System.nanoTime();
        java.util.List<Producto> productos = productoService.listarTodos();
        long fin = System.nanoTime();

        long tiempoNs = fin - inicio;
        double tiempoMs = tiempoNs / 1_000_000.0;

        model.addAttribute("productos", productos);
        model.addAttribute("tiempoNs", tiempoNs);
        model.addAttribute("tiempoMs", String.format("%.3f", tiempoMs));
        model.addAttribute("total", productos.size());

        System.out.println("Tiempo consulta Spring Data JPA: " + tiempoNs + " ns");

        return "index";
    }

    /**
     * Muestra el formulario para crear un nuevo producto.
     */
    @GetMapping("/crear")
    public String mostrarFormulario(Model model) {
        model.addAttribute("producto", new Producto());
        return "crear";
    }

    /**
     * Procesa el formulario para crear un nuevo producto.
     */
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto, RedirectAttributes flash) {
        productoService.crear(producto);
        flash.addFlashAttribute("mensaje", "Producto creado exitosamente.");
        return "redirect:/";
    }

    /**
     * Elimina un producto por su ID.
     */
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        if (productoService.eliminar(id)) {
            flash.addFlashAttribute("mensaje", "Producto eliminado exitosamente.");
        } else {
            flash.addFlashAttribute("error", "No se pudo encontrar el producto.");
        }
        return "redirect:/";
    }
}
