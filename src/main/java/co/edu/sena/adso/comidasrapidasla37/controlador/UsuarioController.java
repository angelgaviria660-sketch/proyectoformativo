package co.edu.sena.adso.comidasrapidasla37.controlador;

import co.edu.sena.adso.comidasrapidasla37.modelo.Usuario;
import co.edu.sena.adso.comidasrapidasla37.servicio.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping("/registro")
    public String formRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuarios/registro";
    }

    @PostMapping("/registro")
    public String registrar(@ModelAttribute Usuario usuario, Model model) {
        try {
            service.registrar(usuario);
            return "redirect:/usuarios/login?registrado";
        } catch (IllegalStateException e) {
            model.addAttribute("error", e.getMessage());
            return "usuarios/registro";
        }
    }

    @GetMapping("/login")
    public String formLogin() {
        return "usuarios/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String correo, @RequestParam String contrasena, Model model) {
        return service.iniciarSesion(correo, contrasena)
                .map(u -> "redirect:/pedidos")
                .orElseGet(() -> {
                    model.addAttribute("error", "Credenciales incorrectas");
                    return "usuarios/login";
                });
    }

    @GetMapping("/recuperar")
    public String formRecuperar() {
        return "usuarios/recuperar";
    }

    @PostMapping("/recuperar")
    public String recuperar(@RequestParam String correo, @RequestParam String nuevaContrasena, Model model) {
        if (service.recuperarContrasena(correo, nuevaContrasena)) {
            return "redirect:/usuarios/login?recuperado";
        }
        model.addAttribute("error", "Usuario no encontrado");
        return "usuarios/recuperar";
    }
}