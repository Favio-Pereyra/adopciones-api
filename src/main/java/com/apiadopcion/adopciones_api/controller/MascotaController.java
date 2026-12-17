package com.apiadopcion.adopciones_api.controller;

import com.apiadopcion.adopciones_api.dto.MascotaRequest;
import com.apiadopcion.adopciones_api.entity.Mascota;
import com.apiadopcion.adopciones_api.service.MascotaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/mascotas")
public class MascotaController {

    private final MascotaService mascotaService;

    public MascotaController(MascotaService mascotaService) {
        this.mascotaService = mascotaService;
    }

    @PostMapping
    @SecurityRequirement(name = "Basic Authentication")
    public ResponseEntity<Mascota> crear(@Valid @RequestBody MascotaRequest request) {
        Mascota mascotaCreada = mascotaService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(mascotaCreada);
    }

    @GetMapping
    public List<Mascota> listarDisponibles() {
        return mascotaService.listarDisponibles();
    }

    @PutMapping("/{id}")
    @SecurityRequirement(name = "Basic Authentication")
    public Mascota actualizar(
            @PathVariable Long id,
            @Valid @RequestBody MascotaRequest request) {

        return mascotaService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @SecurityRequirement(name = "Basic Authentication")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        mascotaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}