package ec.com.turbocar.service.impl;

import ec.com.turbocar.dto.request.ClienteRequest;
import ec.com.turbocar.dto.response.ClienteResponse;
import ec.com.turbocar.dto.response.PageResponse;
import ec.com.turbocar.entity.Cliente;
import ec.com.turbocar.exception.BusinessException;
import ec.com.turbocar.exception.ResourceNotFoundException;
import ec.com.turbocar.mapper.ClienteMapper;
import ec.com.turbocar.repository.ClienteRepository;
import ec.com.turbocar.service.ClienteService;
import ec.com.turbocar.util.GenericSpecificationsBuilder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public ClienteServiceImpl(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }

    @Override
    public ClienteResponse crear(ClienteRequest request) {
        if (clienteRepository.existsByNumeroIdentificacion(request.getNumeroIdentificacion())) {
            throw new BusinessException("Ya existe un cliente con el numero de identificacion: "
                    + request.getNumeroIdentificacion());
        }
        Cliente entity = clienteMapper.toEntity(request);
        Cliente guardado = clienteRepository.save(entity);
        return clienteMapper.toResponse(guardado);
    }

    @Override
    public ClienteResponse actualizar(Long id, ClienteRequest request) {
        Cliente entity = obtenerEntidad(id);
        clienteRepository.findByNumeroIdentificacion(request.getNumeroIdentificacion())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new BusinessException("Ya existe otro cliente con el numero de identificacion: "
                            + request.getNumeroIdentificacion());
                });
        clienteMapper.updateEntityFromRequest(request, entity);
        Cliente actualizado = clienteRepository.save(entity);
        return clienteMapper.toResponse(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        Cliente entity = obtenerEntidad(id);
        entity.setEstado("INACTIVO");
        clienteRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteResponse obtenerPorId(Long id) {
        return clienteMapper.toResponse(obtenerEntidad(id));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ClienteResponse> listar(String search, Pageable pageable) {
        Specification<Cliente> spec = new GenericSpecificationsBuilder<Cliente>().withSearch(search).build();
        Page<Cliente> page = clienteRepository.findAll(spec, pageable);
        return PageResponse.from(page.map(clienteMapper::toResponse));
    }

    private Cliente obtenerEntidad(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Cliente", id));
    }
}
