package co.edu.sena.adso.comidasrapidasla37.controlador;

import co.edu.sena.adso.comidasrapidasla37.modelo.Ingrediente;
import co.edu.sena.adso.comidasrapidasla37.servicio.IngredienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@Controller
@RequestMapping("/inventario")
public class InventarioController {
    private final IngredienteService service;

    public InventarioController(IngredienteService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("ingredientes", service.listarTodos());
        model.addAttribute("alertas", service.obtenerStockBajo(new BigDecimal("5.00")));
        return "inventario/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("ingrediente", new Ingrediente());
        return "inventario/formulario";
    }

    @PostMapping
    public String guardar(@ModelAttribute Ingrediente ingrediente) {
        service.guardar(ingrediente);
        return "redirect:/inventario";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/inventario";
    }
}