package co.edu.sena.adso.comidasrapidasla37.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "detalle_pedido")
public class DetallePedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_pedido")
    private pedido pedido;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_ingrediente")
    private Ingrediente ingrediente;

    @Column(name = "cantidad_usada", nullable = false, precision = 12, scale = 2)
    private BigDecimal cantidadUsada;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public pedido getPedido() { return pedido; }
    public void setPedido(pedido pedido) { this.pedido = pedido; }
    public Ingrediente getIngrediente() { return ingrediente; }
    public void setIngrediente(Ingrediente ingrediente) { this.ingrediente = ingrediente; }
    public BigDecimal getCantidadUsada() { return cantidadUsada; }
    public void setCantidadUsada(BigDecimal cantidadUsada) { this.cantidadUsada = cantidadUsada; }
}