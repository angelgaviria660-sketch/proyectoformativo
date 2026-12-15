package co.edu.sena.adso.comidasrapidasla37.servicio;

import co.edu.sena.adso.comidasrapidasla37.modelo.Pedido;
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

    public List<Pedido> listarTodos() {
        return repo.findAll();
    }

    public Pedido buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
    }

    @Transactional
    public Pedido registrarPedido(Pedido pedido) {
        pedido.setEstado("en preparacion");
        return repo.save(pedido);
    }

    @Transactional
    public Pedido actualizarEstado(Long id, String nuevoEstado) {
        Pedido p = buscarPorId(id);
        p.setEstado(nuevoEstado);
        return repo.save(p);
    }
}