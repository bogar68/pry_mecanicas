package ec.com.turbocar.service.impl;

import ec.com.turbocar.dto.request.AgendaRequest;
import ec.com.turbocar.dto.response.AgendaResponse;
import ec.com.turbocar.dto.response.PageResponse;
import ec.com.turbocar.entity.Agenda;
import ec.com.turbocar.entity.Cliente;
import ec.com.turbocar.entity.Vehiculo;
import ec.com.turbocar.exception.ResourceNotFoundException;
import ec.com.turbocar.mapper.AgendaMapper;
import ec.com.turbocar.repository.AgendaRepository;
import ec.com.turbocar.repository.ClienteRepository;
import ec.com.turbocar.repository.VehiculoRepository;
import ec.com.turbocar.service.AgendaService;
import ec.com.turbocar.util.GenericSpecificationsBuilder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AgendaServiceImpl implements AgendaService {

    private final AgendaRepository agendaRepository;
    private final ClienteRepository clienteRepository;
    private final VehiculoRepository vehiculoRepository;
    private final AgendaMapper agendaMapper;

    public AgendaServiceImpl(AgendaRepository agendaRepository, ClienteRepository clienteRepository,
                              VehiculoRepository vehiculoRepository, AgendaMapper agendaMapper) {
        this.agendaRepository = agendaRepository;
        this.clienteRepository = clienteRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.agendaMapper = agendaMapper;
    }

    @Override
    public AgendaResponse crear(AgendaRequest request) {
        Agenda entity = agendaMapper.toEntity(request);
        aplicarRelaciones(entity, request);
        if (entity.getEstado() == null) {
            entity.setEstado("PENDIENTE");
        }
        Agenda guardado = agendaRepository.save(entity);
        return agendaMapper.toResponse(guardado);
    }

    @Override
    public AgendaResponse actualizar(Long id, AgendaRequest request) {
        Agenda entity = obtenerEntidad(id);
        agendaMapper.updateEntityFromRequest(request, entity);
        aplicarRelaciones(entity, request);
        Agenda actualizado = agendaRepository.save(entity);
        return agendaMapper.toResponse(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        Agenda entity = obtenerEntidad(id);
        entity.setEstado("CANCELADA");
        agendaRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public AgendaResponse obtenerPorId(Long id) {
        return agendaMapper.toResponse(obtenerEntidad(id));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<AgendaResponse> listar(String search, Pageable pageable) {
        Specification<Agenda> spec = new GenericSpecificationsBuilder<Agenda>().withSearch(search).build();
        Page<Agenda> page = agendaRepository.findAll(spec, pageable);
        return PageResponse.from(page.map(agendaMapper::toResponse));
    }

    private void aplicarRelaciones(Agenda entity, AgendaRequest request) {
        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> ResourceNotFoundException.of("Cliente", request.getClienteId()));
        Vehiculo vehiculo = vehiculoRepository.findById(request.getVehiculoId())
                .orElseThrow(() -> ResourceNotFoundException.of("Vehiculo", request.getVehiculoId()));
        entity.setCliente(cliente);
        entity.setVehiculo(vehiculo);
    }

    private Agenda obtenerEntidad(Long id) {
        return agendaRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Agenda", id));
    }
}
