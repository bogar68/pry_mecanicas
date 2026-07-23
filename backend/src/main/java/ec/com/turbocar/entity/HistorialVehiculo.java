package ec.com.turbocar.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "historial_vehiculo")
public class HistorialVehiculo extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehiculo_id", nullable = false)
    private Vehiculo vehiculo;

    @Column(name = "fecha_servicio", nullable = false)
    private LocalDate fechaServicio;

    @Column(name = "tipo_servicio", length = 60, nullable = false)
    private String tipoServicio;

    @Column(name = "descripcion", length = 500)
    private String descripcion;

    @Column(name = "kilometraje")
    private Integer kilometraje;

    @Column(name = "costo", precision = 12, scale = 2)
    private BigDecimal costo;

    @Column(name = "mecanico_responsable", length = 100)
    private String mecanicoResponsable;
}
