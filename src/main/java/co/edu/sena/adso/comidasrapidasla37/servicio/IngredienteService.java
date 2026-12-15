package co.edu.sena.adso.comidasrapidasla37.servicio;

import co.edu.sena.adso.comidasrapidasla37.modelo.Ingrediente;
import co.edu.sena.adso.comidasrapidasla37.repositorio.IngredienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class IngredienteService {
    private final IngredienteRepository repo;

    public IngredienteService(IngredienteRepository repo) {
        this.repo = repo;
    }

    public List<Ingrediente> listarTodos() {
        return repo.findAll();
    }

    public List<Ingrediente> obtenerStockBajo(BigDecimal umbral) {
        return repo.findByCantidadDisponibleLessThanEqual(umbral);
    }

    @Transactional
    public Ingrediente guardar(Ingrediente ingrediente) {
        return repo.save(ingrediente);
    }

    @Transactional
    public void descontarStock(Long idIngrediente, BigDecimal cantidad) {
        Ingrediente ing = repo.findById(idIngrediente)
                .orElseThrow(() -> new IllegalArgumentException("Ingrediente no existe"));
        if (ing.getCantidadDisponible().compareTo(cantidad) < 0) {
            throw new IllegalStateException("Stock insuficiente de: " + ing.getNombre());
        }
        ing.setCantidadDisponible(ing.getCantidadDisponible().subtract(cantidad));
        repo.save(ing);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}