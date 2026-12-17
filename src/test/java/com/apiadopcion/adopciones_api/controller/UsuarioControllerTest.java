
package com.apiadopcion.adopciones_api.controller;

import com.apiadopcion.adopciones_api.dto.UsuarioRequest;
import com.apiadopcion.adopciones_api.entity.Usuario;
import com.apiadopcion.adopciones_api.service.UsuarioService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UsuarioControllerTest {

    private UsuarioService usuarioService;
    private UsuarioController usuarioController;

    @BeforeEach
    void configurar() {
        usuarioService = mock(UsuarioService.class);
        usuarioController = new UsuarioController(usuarioService);
    }

    @Test
    void debeCrearUsuario() {

        UsuarioRequest request = mock(UsuarioRequest.class);
        Usuario usuario = mock(Usuario.class);

        when(usuarioService.crear(request)).thenReturn(usuario);

        var respuesta = usuarioController.crear(request);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertNotNull(respuesta.getBody());
        assertSame(usuario, respuesta.getBody());

        verify(usuarioService).crear(request);
    }
}
