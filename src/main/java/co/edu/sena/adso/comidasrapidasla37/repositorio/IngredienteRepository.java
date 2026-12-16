package co.edu.sena.adso.comidasrapidasla37.repositorio;

import co.edu.sena.adso.comidasrapidasla37.modelo.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;

public interface IngredienteRepository extends JpaRepository<Ingrediente, Long> {
    List<Ingrediente> findByCantidadDisponibleLessThanEqual(BigDecimal minimo);
}