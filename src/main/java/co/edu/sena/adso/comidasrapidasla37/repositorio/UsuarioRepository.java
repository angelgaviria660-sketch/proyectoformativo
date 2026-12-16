package co.edu.sena.adso.comidasrapidasla37.repositorio;

import co.edu.sena.adso.comidasrapidasla37.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
}