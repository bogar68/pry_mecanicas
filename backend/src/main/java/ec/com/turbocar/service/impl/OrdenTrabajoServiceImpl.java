package ec.com.turbocar.service.impl;

import ec.com.turbocar.dto.request.OrdenTrabajoDetalleRequest;
import ec.com.turbocar.dto.request.OrdenTrabajoRequest;
import ec.com.turbocar.dto.response.OrdenTrabajoResponse;
import ec.com.turbocar.dto.response.PageResponse;
import ec.com.turbocar.entity.OrdenTrabajo;
import ec.com.turbocar.entity.OrdenTrabajoDetalle;
import ec.com.turbocar.entity.Vehiculo;
import ec.com.turbocar.exception.ResourceNotFoundException;
import ec.com.turbocar.mapper.OrdenTrabajoMapper;
import ec.com.turbocar.repository.OrdenTrabajoRepository;
import ec.com.turbocar.repository.VehiculoRepository;
import ec.com.turbocar.service.OrdenTrabajoService;
import ec.com.turbocar.util.GenericSpecificationsBuilder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class OrdenTrabajoServiceImpl implements OrdenTrabajoService {

    private final OrdenTrabajoRepository ordenTrabajoRepository;
    private final VehiculoRepository vehiculoRepository;
    private final OrdenTrabajoMapper ordenTrabajoMapper;

    public OrdenTrabajoServiceImpl(OrdenTrabajoRepository ordenTrabajoRepository,
                                    VehiculoRepository vehiculoRepository,
                                    OrdenTrabajoMapper ordenTrabajoMapper) {
        this.ordenTrabajoRepository = ordenTrabajoRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.ordenTrabajoMapper = ordenTrabajoMapper;
    }

    @Override
    public OrdenTrabajoResponse crear(OrdenTrabajoRequest request) {
        Vehiculo vehiculo = obtenerVehiculo(request.getVehiculoId());
        OrdenTrabajo entity = ordenTrabajoMapper.toEntity(request);
        entity.setVehiculo(vehiculo);
        entity.setNumeroOrden(generarNumeroOrden());
        if (entity.getEstado() == null) {
            entity.setEstado("RECIBIDO");
        }
        aplicarDetalles(entity, request.getDetalles());
        OrdenTrabajo guardado = ordenTrabajoRepository.save(entity);
        return ordenTrabajoMapper.toResponse(guardado);
    }

    @Override
    public OrdenTrabajoResponse actualizar(Long id, OrdenTrabajoRequest request) {
        OrdenTrabajo entity = obtenerEntidad(id);
        Vehiculo vehiculo = obtenerVehiculo(request.getVehiculoId());
        ordenTrabajoMapper.updateEntityFromRequest(request, entity);
        entity.setVehiculo(vehiculo);
        entity.limpiarDetalles();
        aplicarDetalles(entity, request.getDetalles());
        OrdenTrabajo actualizado = ordenTrabajoRepository.save(entity);
        return ordenTrabajoMapper.toResponse(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        OrdenTrabajo entity = obtenerEntidad(id);
        entity.setEstado("CANCELADO");
        ordenTrabajoRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public OrdenTrabajoResponse obtenerPorId(Long id) {
        return ordenTrabajoMapper.toResponse(obtenerEntidad(id));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<OrdenTrabajoResponse> listar(String search, Pageable pageable) {
        Specification<OrdenTrabajo> spec = new GenericSpecificationsBuilder<OrdenTrabajo>().withSearch(search).build();
        Page<OrdenTrabajo> page = ordenTrabajoRepository.findAll(spec, pageable);
        return PageResponse.from(page.map(ordenTrabajoMapper::toResponse));
    }

    @Override
    @Transactional(readOnly = true)
    public OrdenTrabajoResponse obtenerParaImpresion(Long id) {
        // Reutiliza el mismo DTO de respuesta: contiene todos los datos
        // necesarios (cliente, vehiculo, items y total) para imprimir la recepcion.
        return obtenerPorId(id);
    }

    private void aplicarDetalles(OrdenTrabajo entity, List<OrdenTrabajoDetalleRequest> detalles) {
        BigDecimal total = BigDecimal.ZERO;
        if (detalles != null) {
            for (OrdenTrabajoDetalleRequest detalleRequest : detalles) {
                OrdenTrabajoDetalle detalle = ordenTrabajoMapper.toDetalleEntity(detalleRequest);
                BigDecimal subtotal = detalleRequest.getPrecioUnitario()
                        .multiply(BigDecimal.valueOf(detalleRequest.getCantidad()));
                detalle.setSubtotal(subtotal);
                entity.agregarDetalle(detalle);
                total = total.add(subtotal);
            }
        }
        entity.setTotal(total);
    }

    private String generarNumeroOrden() {
        long siguiente = ordenTrabajoRepository.count() + 1;
        return String.format("OT-%06d", siguiente);
    }

    private OrdenTrabajo obtenerEntidad(Long id) {
        return ordenTrabajoRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("OrdenTrabajo", id));
    }

    private Vehiculo obtenerVehiculo(Long vehiculoId) {
        return vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> ResourceNotFoundException.of("Vehiculo", vehiculoId));
    }
}
