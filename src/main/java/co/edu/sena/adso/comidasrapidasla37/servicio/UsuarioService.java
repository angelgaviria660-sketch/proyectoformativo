package co.edu.sena.adso.comidasrapidasla37.servicio;

import co.edu.sena.adso.comidasrapidasla37.modelo.Usuario;
import co.edu.sena.adso.comidasrapidasla37.repositorio.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    public Usuario registrar(Usuario usuario) {
        if (repo.existsByCorreo(usuario.getCorreo())) {
            throw new IllegalStateException("El correo ya está registrado.");
        }
        return repo.save(usuario);
    }

    public Optional<Usuario> iniciarSesion(String correo, String contrasena) {
        return repo.findByCorreo(correo)
                .filter(u -> u.getContrasena().equals(contrasena));
    }

    public boolean recuperarContrasena(String correo, String nuevaContrasena) {
        return repo.findByCorreo(correo).map(u -> {
            u.setContrasena(nuevaContrasena);
            repo.save(u);
            return true;
        }).orElse(false);
    }
}