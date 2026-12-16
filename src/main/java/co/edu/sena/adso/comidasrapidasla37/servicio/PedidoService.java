package co.edu.sena.adso.comidasrapidasla37.servicio;

import co.edu.sena.adso.comidasrapidasla37.modelo.pedido;
import co.edu.sena.adso.comidasrapidasla37.repositorio.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PedidoService {
    private final PedidoRepository repo;

    public PedidoService(PedidoRepository repo) {
        this.repo = repo;
    }

    public List<pedido> listarTodos() {
        return repo.findAll();
    }

    public pedido buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
    }

    @Transactional
    public pedido registrarPedido(pedido pedido) {
        pedido.setEstado("en preparacion");
        return repo.save(pedido);
    }

    @Transactional
    public pedido actualizarEstado(Long id, String nuevoEstado) {
        pedido p = buscarPorId(id);
        p.setEstado(nuevoEstado);
        return repo.save(p);
    }
}