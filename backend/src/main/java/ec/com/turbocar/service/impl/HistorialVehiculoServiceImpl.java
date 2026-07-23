package ec.com.turbocar.service.impl;

import ec.com.turbocar.dto.request.HistorialVehiculoRequest;
import ec.com.turbocar.dto.response.HistorialVehiculoResponse;
import ec.com.turbocar.dto.response.PageResponse;
import ec.com.turbocar.entity.HistorialVehiculo;
import ec.com.turbocar.entity.Vehiculo;
import ec.com.turbocar.exception.ResourceNotFoundException;
import ec.com.turbocar.mapper.HistorialVehiculoMapper;
import ec.com.turbocar.repository.HistorialVehiculoRepository;
import ec.com.turbocar.repository.VehiculoRepository;
import ec.com.turbocar.service.HistorialVehiculoService;
import ec.com.turbocar.util.GenericSpecificationsBuilder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class HistorialVehiculoServiceImpl implements HistorialVehiculoService {

    private final HistorialVehiculoRepository historialVehiculoRepository;
    private final VehiculoRepository vehiculoRepository;
    private final HistorialVehiculoMapper historialVehiculoMapper;

    public HistorialVehiculoServiceImpl(HistorialVehiculoRepository historialVehiculoRepository,
                                         VehiculoRepository vehiculoRepository,
                                         HistorialVehiculoMapper historialVehiculoMapper) {
        this.historialVehiculoRepository = historialVehiculoRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.historialVehiculoMapper = historialVehiculoMapper;
    }

    @Override
    public HistorialVehiculoResponse crear(HistorialVehiculoRequest request) {
        Vehiculo vehiculo = obtenerVehiculo(request.getVehiculoId());
        HistorialVehiculo entity = historialVehiculoMapper.toEntity(request);
        entity.setVehiculo(vehiculo);
        HistorialVehiculo guardado = historialVehiculoRepository.save(entity);
        return historialVehiculoMapper.toResponse(guardado);
    }

    @Override
    public HistorialVehiculoResponse actualizar(Long id, HistorialVehiculoRequest request) {
        HistorialVehiculo entity = obtenerEntidad(id);
        Vehiculo vehiculo = obtenerVehiculo(request.getVehiculoId());
        historialVehiculoMapper.updateEntityFromRequest(request, entity);
        entity.setVehiculo(vehiculo);
        HistorialVehiculo actualizado = historialVehiculoRepository.save(entity);
        return historialVehiculoMapper.toResponse(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        HistorialVehiculo entity = obtenerEntidad(id);
        entity.setEstado("INACTIVO");
        historialVehiculoRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public HistorialVehiculoResponse obtenerPorId(Long id) {
        return historialVehiculoMapper.toResponse(obtenerEntidad(id));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<HistorialVehiculoResponse> listar(String search, Pageable pageable) {
        Specification<HistorialVehiculo> spec = new GenericSpecificationsBuilder<HistorialVehiculo>()
                .withSearch(search).build();
        Page<HistorialVehiculo> page = historialVehiculoRepository.findAll(spec, pageable);
        return PageResponse.from(page.map(historialVehiculoMapper::toResponse));
    }

    private HistorialVehiculo obtenerEntidad(Long id) {
        return historialVehiculoRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("HistorialVehiculo", id));
    }

    private Vehiculo obtenerVehiculo(Long vehiculoId) {
        return vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> ResourceNotFoundException.of("Vehiculo", vehiculoId));
    }
}
