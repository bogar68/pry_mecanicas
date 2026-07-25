package ec.com.turbocar.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Respuesta de Orden de Trabajo")
public class OrdenTrabajoResponse {

    @Schema(description = "Identificador único de la orden")
    private Long id;
    @Schema(description = "Número de orden")
    private String numeroOrden;
    @Schema(description = "Identificador del vehículo")
    private Long vehiculoId;
    @Schema(description = "Placa del vehículo")
    private String vehiculoPlaca;
    @Schema(description = "Nombre completo del cliente")
    private String clienteNombreCompleto;
    @Schema(description = "Fecha de ingreso del vehículo")
    private LocalDateTime fechaIngreso;
    @Schema(description = "Fecha estimada de entrega")
    private LocalDateTime fechaEntregaEstimada;
    @Schema(description = "Fecha real de entrega")
    private LocalDateTime fechaEntregaReal;
    @Schema(description = "Kilometraje al ingreso")
    private Integer kilometrajeIngreso;
    @Schema(description = "Diagnóstico inicial")
    private String diagnosticoInicial;
    @Schema(description = "Mecánico asignado")
    private String mecanicoAsignado;
    @Schema(description = "Observaciones adicionales")
    private String observaciones;
    @Schema(description = "Total de la orden")
    private BigDecimal total;
    @Schema(description = "Estado de la orden")
    private String estado;
    @Schema(description = "Detalles de la orden de trabajo")
    private List<OrdenTrabajoDetalleResponse> detalles;
    @Schema(description = "Fecha de creación del registro")
    private LocalDateTime fechaCreacion;
    @Schema(description = "Usuario que creó el registro")
    private String usuarioCreacion;
    @Schema(description = "Fecha de última modificación")
    private LocalDateTime fechaModificacion;
    @Schema(description = "Usuario que modificó el registro")
    private String usuarioModificacion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroOrden() {
        return numeroOrden;
    }

    public void setNumeroOrden(String numeroOrden) {
        this.numeroOrden = numeroOrden;
    }

    public Long getVehiculoId() {
        return vehiculoId;
    }

    public void setVehiculoId(Long vehiculoId) {
        this.vehiculoId = vehiculoId;
    }

    public String getVehiculoPlaca() {
        return vehiculoPlaca;
    }

    public void setVehiculoPlaca(String vehiculoPlaca) {
        this.vehiculoPlaca = vehiculoPlaca;
    }

    public String getClienteNombreCompleto() {
        return clienteNombreCompleto;
    }

    public void setClienteNombreCompleto(String clienteNombreCompleto) {
        this.clienteNombreCompleto = clienteNombreCompleto;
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

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<OrdenTrabajoDetalleResponse> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<OrdenTrabajoDetalleResponse> detalles) {
        this.detalles = detalles;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public LocalDateTime getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(LocalDateTime fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public String getUsuarioModificacion() {
        return usuarioModificacion;
    }

    public void setUsuarioModificacion(String usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
    }
}
