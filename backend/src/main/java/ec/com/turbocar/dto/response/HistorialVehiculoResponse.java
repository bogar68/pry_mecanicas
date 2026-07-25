package ec.com.turbocar.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "Respuesta de Historial de Vehículo")
public class HistorialVehiculoResponse {

    @Schema(description = "Identificador único del historial")
    private Long id;
    @Schema(description = "Identificador del vehículo")
    private Long vehiculoId;
    @Schema(description = "Placa del vehículo")
    private String vehiculoPlaca;
    @Schema(description = "Fecha del servicio")
    private LocalDate fechaServicio;
    @Schema(description = "Tipo de servicio")
    private String tipoServicio;
    @Schema(description = "Descripción del servicio")
    private String descripcion;
    @Schema(description = "Kilometraje al momento del servicio")
    private Integer kilometraje;
    @Schema(description = "Costo del servicio")
    private BigDecimal costo;
    @Schema(description = "Mecánico responsable")
    private String mecanicoResponsable;
    @Schema(description = "Estado del registro")
    private String estado;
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

    public LocalDate getFechaServicio() {
        return fechaServicio;
    }

    public void setFechaServicio(LocalDate fechaServicio) {
        this.fechaServicio = fechaServicio;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(Integer kilometraje) {
        this.kilometraje = kilometraje;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    public String getMecanicoResponsable() {
        return mecanicoResponsable;
    }

    public void setMecanicoResponsable(String mecanicoResponsable) {
        this.mecanicoResponsable = mecanicoResponsable;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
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
