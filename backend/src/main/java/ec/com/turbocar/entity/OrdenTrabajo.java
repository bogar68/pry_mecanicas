package ec.com.turbocar.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "orden_trabajo", uniqueConstraints = {
        @UniqueConstraint(name = "uk_orden_trabajo_numero", columnNames = "numero_orden")
})
public class OrdenTrabajo extends BaseEntity {

    @Column(name = "numero_orden", length = 20, nullable = false)
    private String numeroOrden;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehiculo_id", nullable = false)
    private Vehiculo vehiculo;

    @Column(name = "fecha_ingreso", nullable = false)
    private LocalDateTime fechaIngreso;

    @Column(name = "fecha_entrega_estimada")
    private LocalDateTime fechaEntregaEstimada;

    @Column(name = "fecha_entrega_real")
    private LocalDateTime fechaEntregaReal;

    @Column(name = "kilometraje_ingreso")
    private Integer kilometrajeIngreso;

    @Column(name = "diagnostico_inicial", length = 1000)
    private String diagnosticoInicial;

    @Column(name = "mecanico_asignado", length = 100)
    private String mecanicoAsignado;

    @Column(name = "observaciones", length = 500)
    private String observaciones;

    @Column(name = "total", precision = 12, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    @OneToMany(mappedBy = "ordenTrabajo", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "orden_index")
    private List<OrdenTrabajoDetalle> detalles = new ArrayList<>();

    public void agregarDetalle(OrdenTrabajoDetalle detalle) {
        detalle.setOrdenTrabajo(this);
        this.detalles.add(detalle);
    }

    public void limpiarDetalles() {
        this.detalles.forEach(d -> d.setOrdenTrabajo(null));
        this.detalles.clear();
    }
}
