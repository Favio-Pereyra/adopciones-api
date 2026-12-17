package com.apiadopcion.adopciones_api.controller;

import com.apiadopcion.adopciones_api.dto.AdopcionRequest;
import com.apiadopcion.adopciones_api.entity.Adopcion;
import com.apiadopcion.adopciones_api.service.AdopcionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/adopciones")
public class AdopcionController {

    private final AdopcionService adopcionService;

    public AdopcionController(AdopcionService adopcionService) {
        this.adopcionService = adopcionService;
    }

    @PostMapping
    @SecurityRequirement(name = "Basic Authentication")
    public ResponseEntity<Adopcion> crear(
            @Valid @RequestBody AdopcionRequest request) {

        Adopcion adopcionCreada = adopcionService.crear(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(adopcionCreada);
    }
}