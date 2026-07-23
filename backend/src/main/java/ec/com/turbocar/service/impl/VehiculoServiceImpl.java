package ec.com.turbocar.service.impl;

import ec.com.turbocar.dto.request.VehiculoRequest;
import ec.com.turbocar.dto.response.PageResponse;
import ec.com.turbocar.dto.response.VehiculoResponse;
import ec.com.turbocar.entity.Cliente;
import ec.com.turbocar.entity.Vehiculo;
import ec.com.turbocar.exception.BusinessException;
import ec.com.turbocar.exception.ResourceNotFoundException;
import ec.com.turbocar.mapper.VehiculoMapper;
import ec.com.turbocar.repository.ClienteRepository;
import ec.com.turbocar.repository.VehiculoRepository;
import ec.com.turbocar.service.VehiculoService;
import ec.com.turbocar.util.GenericSpecificationsBuilder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class VehiculoServiceImpl implements VehiculoService {

    private final VehiculoRepository vehiculoRepository;
    private final ClienteRepository clienteRepository;
    private final VehiculoMapper vehiculoMapper;

    public VehiculoServiceImpl(VehiculoRepository vehiculoRepository, ClienteRepository clienteRepository,
                                VehiculoMapper vehiculoMapper) {
        this.vehiculoRepository = vehiculoRepository;
        this.clienteRepository = clienteRepository;
        this.vehiculoMapper = vehiculoMapper;
    }

    @Override
    public VehiculoResponse crear(VehiculoRequest request) {
        if (vehiculoRepository.existsByPlaca(request.getPlaca())) {
            throw new BusinessException("Ya existe un vehiculo con la placa: " + request.getPlaca());
        }
        Cliente cliente = obtenerCliente(request.getClienteId());
        Vehiculo entity = vehiculoMapper.toEntity(request);
        entity.setCliente(cliente);
        Vehiculo guardado = vehiculoRepository.save(entity);
        return vehiculoMapper.toResponse(guardado);
    }

    @Override
    public VehiculoResponse actualizar(Long id, VehiculoRequest request) {
        Vehiculo entity = obtenerEntidad(id);
        vehiculoRepository.findByPlaca(request.getPlaca())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new BusinessException("Ya existe otro vehiculo con la placa: " + request.getPlaca());
                });
        Cliente cliente = obtenerCliente(request.getClienteId());
        vehiculoMapper.updateEntityFromRequest(request, entity);
        entity.setCliente(cliente);
        Vehiculo actualizado = vehiculoRepository.save(entity);
        return vehiculoMapper.toResponse(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        Vehiculo entity = obtenerEntidad(id);
        entity.setEstado("INACTIVO");
        vehiculoRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculoResponse obtenerPorId(Long id) {
        return vehiculoMapper.toResponse(obtenerEntidad(id));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<VehiculoResponse> listar(String search, Pageable pageable) {
        Specification<Vehiculo> spec = new GenericSpecificationsBuilder<Vehiculo>().withSearch(search).build();
        Page<Vehiculo> page = vehiculoRepository.findAll(spec, pageable);
        return PageResponse.from(page.map(vehiculoMapper::toResponse));
    }

    private Vehiculo obtenerEntidad(Long id) {
        return vehiculoRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Vehiculo", id));
    }

    private Cliente obtenerCliente(Long clienteId) {
        return clienteRepository.findById(clienteId)
                .orElseThrow(() -> ResourceNotFoundException.of("Cliente", clienteId));
    }
}
