package com.apiadopcion.adopciones_api.controller;

import com.apiadopcion.adopciones_api.dto.TipoMascotaRequest;
import com.apiadopcion.adopciones_api.entity.TipoMascota;
import com.apiadopcion.adopciones_api.service.TipoMascotaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-mascota")
public class TipoMascotaController {

    private final TipoMascotaService tipoMascotaService;

    public TipoMascotaController(TipoMascotaService tipoMascotaService) {
        this.tipoMascotaService = tipoMascotaService;
    }

    @PostMapping
    @SecurityRequirement(name = "Basic Authentication")
    public ResponseEntity<TipoMascota> crear(
            @Valid @RequestBody TipoMascotaRequest request) {

        TipoMascota tipoCreado = tipoMascotaService.crear(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(tipoCreado);
    }

    @GetMapping
    public List<TipoMascota> listar() {
        return tipoMascotaService.listar();
    }
}