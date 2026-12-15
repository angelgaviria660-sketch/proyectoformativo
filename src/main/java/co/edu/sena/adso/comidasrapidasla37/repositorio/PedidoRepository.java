package co.edu.sena.adso.comidasrapidasla37.repositorio;

import co.edu.sena.adso.comidasrapidasla37.modelo.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByUsuarioId(Long idUsuario);
    List<Pedido> findByFecha(LocalDate fecha);
}