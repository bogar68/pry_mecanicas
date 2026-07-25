package ec.com.turbocar.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Respuesta de Vehículo")
public class VehiculoResponse {

    @Schema(description = "Identificador único del vehículo")
    private Long id;
    @Schema(description = "Placa del vehículo")
    private String placa;
    @Schema(description = "Marca del vehículo")
    private String marca;
    @Schema(description = "Modelo del vehículo")
    private String modelo;
    @Schema(description = "Año de fabricación")
    private Integer anio;
    @Schema(description = "Color del vehículo")
    private String color;
    @Schema(description = "Tipo de vehículo")
    private String tipoVehiculo;
    @Schema(description = "Kilometraje actual")
    private Integer kilometrajeActual;
    @Schema(description = "Identificador del cliente propietario")
    private Long clienteId;
    @Schema(description = "Nombre completo del cliente propietario")
    private String clienteNombreCompleto;
    @Schema(description = "Estado del vehículo (ACTIVO/INACTIVO)")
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

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public Integer getKilometrajeActual() {
        return kilometrajeActual;
    }

    public void setKilometrajeActual(Integer kilometrajeActual) {
        this.kilometrajeActual = kilometrajeActual;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getClienteNombreCompleto() {
        return clienteNombreCompleto;
    }

    public void setClienteNombreCompleto(String clienteNombreCompleto) {
        this.clienteNombreCompleto = clienteNombreCompleto;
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
