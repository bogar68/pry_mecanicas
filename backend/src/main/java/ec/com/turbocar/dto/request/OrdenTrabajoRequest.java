package ec.com.turbocar.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrdenTrabajoRequest {

    @NotNull(message = "El vehiculo es obligatorio")
    private Long vehiculoId;

    @NotNull(message = "La fecha de ingreso es obligatoria")
    private LocalDateTime fechaIngreso;

    private LocalDateTime fechaEntregaEstimada;

    private LocalDateTime fechaEntregaReal;

    @Min(value = 0, message = "El kilometraje no puede ser negativo")
    private Integer kilometrajeIngreso;

    @Size(max = 1000)
    private String diagnosticoInicial;

    @Size(max = 100)
    private String mecanicoAsignado;

    @Size(max = 500)
    private String observaciones;

    private String estado;

    @Valid
    private List<OrdenTrabajoDetalleRequest> detalles = new ArrayList<>();

    public Long getVehiculoId() {
        return vehiculoId;
    }

    public void setVehiculoId(Long vehiculoId) {
        this.vehiculoId = vehiculoId;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDateTime fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public LocalDateTime getFechaEntregaEstimada() {
        return fechaEntregaEstimada;
    }

    public void setFechaEntregaEstimada(LocalDateTime fechaEntregaEstimada) {
        this.fechaEntregaEstimada = fechaEntregaEstimada;
    }

    public LocalDateTime getFechaEntregaReal() {
        return fechaEntregaReal;
    }

    public void setFechaEntregaReal(LocalDateTime fechaEntregaReal) {
        this.fechaEntregaReal = fechaEntregaReal;
    }

    public Integer getKilometrajeIngreso() {
        return kilometrajeIngreso;
    }

    public void setKilometrajeIngreso(Integer kilometrajeIngreso) {
        this.kilometrajeIngreso = kilometrajeIngreso;
    }

    public String getDiagnosticoInicial() {
        return diagnosticoInicial;
    }

    public void setDiagnosticoInicial(String diagnosticoInicial) {
        this.diagnosticoInicial = diagnosticoInicial;
    }

    public String getMecanicoAsignado() {
        return mecanicoAsignado;
    }

    public void setMecanicoAsignado(String mecanicoAsignado) {
        this.mecanicoAsignado = mecanicoAsignado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<OrdenTrabajoDetalleRequest> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<OrdenTrabajoDetalleRequest> detalles) {
        this.detalles = detalles;
    }
}
