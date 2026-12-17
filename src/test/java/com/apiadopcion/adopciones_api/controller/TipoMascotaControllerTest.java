
package com.apiadopcion.adopciones_api.controller;

import com.apiadopcion.adopciones_api.dto.TipoMascotaRequest;
import com.apiadopcion.adopciones_api.entity.TipoMascota;
import com.apiadopcion.adopciones_api.service.TipoMascotaService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TipoMascotaControllerTest {

    private TipoMascotaService tipoMascotaService;
    private TipoMascotaController tipoMascotaController;

    @BeforeEach
    void configurar() {
        tipoMascotaService = mock(TipoMascotaService.class);
        tipoMascotaController =
                new TipoMascotaController(tipoMascotaService);
    }

    @Test
    void debeCrearTipoMascota() {

        TipoMascotaRequest request = new TipoMascotaRequest();
        request.setNombre("Gato");

        TipoMascota tipo = new TipoMascota("Gato");

        when(tipoMascotaService.crear(request))
                .thenReturn(tipo);

        var respuesta = tipoMascotaController.crear(request);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertNotNull(respuesta.getBody());
        assertEquals("Gato", respuesta.getBody().getNombre());

        verify(tipoMascotaService).crear(request);
    }

    @Test
    void debeListarTiposMascota() {

        List<TipoMascota> tipos = List.of(
                new TipoMascota("Perro"),
                new TipoMascota("Gato")
        );

        when(tipoMascotaService.listar()).thenReturn(tipos);

        var respuesta = tipoMascotaController.listar();

        assertEquals(2, respuesta.size());
        assertEquals("Perro", respuesta.get(0).getNombre());
        assertEquals("Gato", respuesta.get(1).getNombre());

        verify(tipoMascotaService).listar();
    }
}
