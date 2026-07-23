package ec.com.turbocar.controller;

import ec.com.turbocar.dto.request.AgendaRequest;
import ec.com.turbocar.dto.response.AgendaResponse;
import ec.com.turbocar.dto.response.PageResponse;
import ec.com.turbocar.service.AgendaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/agenda")
@Tag(name = "Agenda", description = "Gestion de citas del taller")
public class AgendaController {

    private final AgendaService agendaService;

    public AgendaController(AgendaService agendaService) {
        this.agendaService = agendaService;
    }

    @PostMapping
    @Operation(summary = "Registrar una nueva cita")
    public ResponseEntity<AgendaResponse> crear(@Valid @RequestBody AgendaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(agendaService.crear(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una cita existente")
    public ResponseEntity<AgendaResponse> actualizar(@PathVariable Long id, @Valid @RequestBody AgendaRequest request) {
        return ResponseEntity.ok(agendaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Cancelar una cita")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        agendaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una cita por id")
    public ResponseEntity<AgendaResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(agendaService.obtenerPorId(id));
    }

    @GetMapping
    @Operation(summary = "Listar citas con paginacion, orden y filtros dinamicos",
            description = "Ejemplo: /api/v1/agenda?search=estado:PENDIENTE,fechaCita>=2026-07-01&page=0&size=10&sort=fechaCita,asc")
    public ResponseEntity<PageResponse<AgendaResponse>> listar(
            @RequestParam(required = false) String search,
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return ResponseEntity.ok(agendaService.listar(search, pageable));
    }
}
