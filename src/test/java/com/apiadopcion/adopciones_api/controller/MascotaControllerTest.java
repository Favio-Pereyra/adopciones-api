
package com.apiadopcion.adopciones_api.controller;

import com.apiadopcion.adopciones_api.dto.MascotaRequest;
import com.apiadopcion.adopciones_api.entity.Mascota;
import com.apiadopcion.adopciones_api.entity.TipoMascota;
import com.apiadopcion.adopciones_api.service.MascotaService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MascotaControllerTest {

    private MascotaService mascotaService;
    private MascotaController mascotaController;

    @BeforeEach
    void configurar() {
        mascotaService = mock(MascotaService.class);
        mascotaController = new MascotaController(mascotaService);
    }

    @Test
    void debeCrearMascota() {
        MascotaRequest request = new MascotaRequest();
        request.setNombre("Toby");
        request.setEdad(3);
        request.setTipoMascotaId(1L);
        request.setDisponible(true);

        TipoMascota tipo = new TipoMascota("Perro");
        Mascota mascota = new Mascota("Toby", tipo, 3, true);

        when(mascotaService.crear(request)).thenReturn(mascota);

        var respuesta = mascotaController.crear(request);

        assertEquals(201, respuesta.getStatusCode().value());
        assertEquals("Toby", respuesta.getBody().getNombre());
        verify(mascotaService).crear(request);
    }

    @Test
    void debeListarMascotas() {
        Mascota mascota = new Mascota(
                "Toby", new TipoMascota("Perro"), 3, true
        );

        when(mascotaService.listarDisponibles())
                .thenReturn(List.of(mascota));

        var respuesta = mascotaController.listarDisponibles();

        assertEquals(1, respuesta.size());
        assertEquals("Toby", respuesta.get(0).getNombre());
        verify(mascotaService).listarDisponibles();
    }

    @Test
    void debeActualizarMascota() {
        MascotaRequest request = new MascotaRequest();
        request.setNombre("Toby");
        request.setEdad(4);
        request.setTipoMascotaId(1L);
        request.setDisponible(true);

        Mascota mascotaActualizada = new Mascota(
                "Toby", new TipoMascota("Perro"), 4, true
        );

        when(mascotaService.actualizar(2L, request))
                .thenReturn(mascotaActualizada);

        var respuesta = mascotaController.actualizar(2L, request);

        assertEquals("Toby", respuesta.getNombre());
        assertEquals(4, respuesta.getEdad());
        verify(mascotaService).actualizar(2L, request);
    }

    @Test
    void debeEliminarMascota() {
        doNothing().when(mascotaService).eliminar(2L);

        var respuesta = mascotaController.eliminar(2L);

        assertEquals(204, respuesta.getStatusCode().value());
        assertNull(respuesta.getBody());
        verify(mascotaService).eliminar(2L);
    }
}
