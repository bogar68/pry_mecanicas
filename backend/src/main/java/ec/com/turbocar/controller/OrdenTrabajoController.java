package ec.com.turbocar.controller;

import ec.com.turbocar.dto.request.OrdenTrabajoRequest;
import ec.com.turbocar.dto.response.OrdenTrabajoResponse;
import ec.com.turbocar.dto.response.PageResponse;
import ec.com.turbocar.service.OrdenTrabajoService;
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
@RequestMapping("/api/v1/ordenes-trabajo")
@Tag(name = "Ordenes de Trabajo", description = "Gestion de ordenes de trabajo del taller")
public class OrdenTrabajoController {

    private final OrdenTrabajoService ordenTrabajoService;

    public OrdenTrabajoController(OrdenTrabajoService ordenTrabajoService) {
        this.ordenTrabajoService = ordenTrabajoService;
    }

    @PostMapping
    @Operation(summary = "Registrar una nueva orden de trabajo")
    public ResponseEntity<OrdenTrabajoResponse> crear(@Valid @RequestBody OrdenTrabajoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ordenTrabajoService.crear(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una orden de trabajo existente")
    public ResponseEntity<OrdenTrabajoResponse> actualizar(@PathVariable Long id,
                                                            @Valid @RequestBody OrdenTrabajoRequest request) {
        return ResponseEntity.ok(ordenTrabajoService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Cancelar una orden de trabajo")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ordenTrabajoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una orden de trabajo por id")
    public ResponseEntity<OrdenTrabajoResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ordenTrabajoService.obtenerPorId(id));
    }

    @GetMapping
    @Operation(summary = "Listar ordenes de trabajo con paginacion, orden y filtros dinamicos",
            description = "Ejemplo: /api/v1/ordenes-trabajo?search=estado:EN_PROCESO&page=0&size=10&sort=fechaIngreso,desc")
    public ResponseEntity<PageResponse<OrdenTrabajoResponse>> listar(
            @RequestParam(required = false) String search,
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return ResponseEntity.ok(ordenTrabajoService.listar(search, pageable));
    }

    @GetMapping("/{id}/impresion")
    @Operation(summary = "Obtener los datos estructurados para imprimir la recepcion/orden de trabajo")
    public ResponseEntity<OrdenTrabajoResponse> obtenerParaImpresion(@PathVariable Long id) {
        return ResponseEntity.ok(ordenTrabajoService.obtenerParaImpresion(id));
    }
}
