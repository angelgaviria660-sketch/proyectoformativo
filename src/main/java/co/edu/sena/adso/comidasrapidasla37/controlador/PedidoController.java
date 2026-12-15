package co.edu.sena.adso.comidasrapidasla37.controlador;

import co.edu.sena.adso.comidasrapidasla37.modelo.Pedido;
import co.edu.sena.adso.comidasrapidasla37.servicio.PedidoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pedidos", service.listarTodos());
        return "pedidos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("pedido", new Pedido());
        return "pedidos/formulario";
    }

    @PostMapping
    public String guardar(@ModelAttribute Pedido pedido) {
        service.registrarPedido(pedido);
        return "redirect:/pedidos";
    }

    @GetMapping("/{id}/estado")
    public String verEstado(@PathVariable Long id, Model model) {
        model.addAttribute("pedido", service.buscarPorId(id));
        return "pedidos/estado";
    }

    @PostMapping("/{id}/estado")
    public String cambiarEstado(@PathVariable Long id, @RequestParam String estado) {
        service.actualizarEstado(id, estado);
        return "redirect:/pedidos";
    }
}