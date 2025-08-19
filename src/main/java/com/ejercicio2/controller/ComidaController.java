package com.ejercicio2.controller;

import com.ejercicio2.dto.ComidaRequest;
import com.ejercicio2.model.Comida;
import com.ejercicio2.service.ComidaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/comidas")
@PreAuthorize("hasAuthority('SCOPE_read')")
@Tag(name = "Comida", description = "API para gestión de comidas")
@SecurityRequirement(name = "bearerAuth")
public class ComidaController {

    private final ComidaService comidaService;

    @Autowired
    public ComidaController(ComidaService comidaService) {
        this.comidaService = comidaService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_read')")
    @Operation(summary = "Obtener todas las comidas", description = "Retorna una lista de todas las comidas disponibles")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de comidas obtenida exitosamente",
                    content = @Content(schema = @Schema(implementation = Comida.class))),
            @ApiResponse(responseCode = "401", description = "No autorizado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido")
    })
    public ResponseEntity<List<Comida>> getAllComidas() {
        List<Comida> comidas = comidaService.findAll();
        return ResponseEntity.ok(comidas);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_read')")
    @Operation(summary = "Obtener comida por ID", description = "Retorna una comida específica por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comida encontrada exitosamente",
                    content = @Content(schema = @Schema(implementation = Comida.class))),
            @ApiResponse(responseCode = "404", description = "Comida no encontrada"),
            @ApiResponse(responseCode = "401", description = "No autorizado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido")
    })
    public ResponseEntity<Comida> getComidaById(
            @Parameter(description = "ID de la comida", required = true) @PathVariable Long id) {
        Optional<Comida> comida = comidaService.findById(id);
        return comida.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasAuthority('SCOPE_write')")
    @Operation(summary = "Crear nueva comida", description = "Crea una nueva comida en el sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Comida creada exitosamente",
                    content = @Content(schema = @Schema(implementation = Comida.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "401", description = "No autorizado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido")
    })
    public ResponseEntity<Comida> createComida(
            @Parameter(description = "Datos de la comida a crear", required = true)
            @Valid @RequestBody ComidaRequest comidaRequest) {
        Comida nuevaComida = comidaService.save(comidaRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaComida);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_write')")
    @Operation(summary = "Actualizar comida existente", description = "Actualiza una comida existente por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comida actualizada exitosamente",
                    content = @Content(schema = @Schema(implementation = Comida.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Comida no encontrada"),
            @ApiResponse(responseCode = "401", description = "No autorizado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido")
    })
    public ResponseEntity<Comida> updateComida(
            @Parameter(description = "ID de la comida a actualizar", required = true) @PathVariable Long id,
            @Parameter(description = "Datos actualizados de la comida", required = true)
            @Valid @RequestBody ComidaRequest comidaRequest) {
        Optional<Comida> updatedComida = comidaService.update(id, comidaRequest);
        return updatedComida.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_write')")
    @Operation(summary = "Eliminar comida", description = "Elimina una comida existente por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Comida eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Comida no encontrada"),
            @ApiResponse(responseCode = "401", description = "No autorizado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido")
    })
    public ResponseEntity<Void> deleteComida(
            @Parameter(description = "ID de la comida a eliminar", required = true) @PathVariable Long id) {
        boolean deleted = comidaService.deleteById(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

