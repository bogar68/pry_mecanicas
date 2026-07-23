package ec.com.turbocar.service;

import ec.com.turbocar.dto.request.OrdenTrabajoRequest;
import ec.com.turbocar.dto.response.OrdenTrabajoResponse;
import ec.com.turbocar.dto.response.PageResponse;
import org.springframework.data.domain.Pageable;

public interface OrdenTrabajoService {

    OrdenTrabajoResponse crear(OrdenTrabajoRequest request);

    OrdenTrabajoResponse actualizar(Long id, OrdenTrabajoRequest request);

    void eliminar(Long id);

    OrdenTrabajoResponse obtenerPorId(Long id);

    PageResponse<OrdenTrabajoResponse> listar(String search, Pageable pageable);

    OrdenTrabajoResponse obtenerParaImpresion(Long id);
}
