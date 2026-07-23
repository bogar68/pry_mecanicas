package ec.com.turbocar.service;

import ec.com.turbocar.dto.request.AgendaRequest;
import ec.com.turbocar.dto.response.AgendaResponse;
import ec.com.turbocar.dto.response.PageResponse;
import org.springframework.data.domain.Pageable;

public interface AgendaService {

    AgendaResponse crear(AgendaRequest request);

    AgendaResponse actualizar(Long id, AgendaRequest request);

    void eliminar(Long id);

    AgendaResponse obtenerPorId(Long id);

    PageResponse<AgendaResponse> listar(String search, Pageable pageable);
}
