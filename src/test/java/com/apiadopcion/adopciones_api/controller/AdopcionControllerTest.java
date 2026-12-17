
package com.apiadopcion.adopciones_api.controller;

import com.apiadopcion.adopciones_api.dto.AdopcionRequest;
import com.apiadopcion.adopciones_api.entity.Adopcion;
import com.apiadopcion.adopciones_api.service.AdopcionService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AdopcionControllerTest {

    private AdopcionService adopcionService;
    private AdopcionController adopcionController;

    @BeforeEach
    void configurar() {
        adopcionService = mock(AdopcionService.class);
        adopcionController =
                new AdopcionController(adopcionService);
    }

    @Test
    void debeCrearAdopcion() {

        AdopcionRequest request = mock(AdopcionRequest.class);
        Adopcion adopcion = mock(Adopcion.class);

        when(adopcionService.crear(request))
                .thenReturn(adopcion);

        var respuesta = adopcionController.crear(request);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertNotNull(respuesta.getBody());
        assertSame(adopcion, respuesta.getBody());

        verify(adopcionService).crear(request);
    }
}
