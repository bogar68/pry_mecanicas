package ec.com.turbocar.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class VehiculoRequest {

    @NotBlank(message = "La placa es obligatoria")
    @Size(max = 15)
    private String placa;

    @NotBlank(message = "La marca es obligatoria")
    @Size(max = 60)
    private String marca;

    @NotBlank(message = "El modelo es obligatorio")
    @Size(max = 60)
    private String modelo;

    @Min(value = 1950, message = "El anio no es valido")
    private Integer anio;

    @Size(max = 30)
    private String color;

    @Size(max = 30)
    private String tipoVehiculo;

    @Min(value = 0, message = "El kilometraje no puede ser negativo")
    private Integer kilometrajeActual;

    @NotNull(message = "El cliente es obligatorio")
    private Long clienteId;

    private String estado;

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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
