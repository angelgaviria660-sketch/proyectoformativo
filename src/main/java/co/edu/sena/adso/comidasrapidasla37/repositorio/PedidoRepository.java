package co.edu.sena.adso.comidasrapidasla37.repositorio;

import co.edu.sena.adso.comidasrapidasla37.modelo.pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface PedidoRepository extends JpaRepository<pedido, Long> {
    List<pedido> findByUsuarioId(Long idUsuario);
    List<pedido> findByFecha(LocalDate fecha);
}