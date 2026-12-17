package com.apiadopcion.adopciones_api.service;

import com.apiadopcion.adopciones_api.dto.UsuarioRequest;
import com.apiadopcion.adopciones_api.entity.Usuario;
import com.apiadopcion.adopciones_api.exception.RecursoNoEncontradoException;
import com.apiadopcion.adopciones_api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario crear(UsuarioRequest request) {
        Usuario usuario = new Usuario(
                request.getNombre(),
                request.getCorreo(),
                request.getTelefono()
        );

        return usuarioRepository.save(usuario);
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Usuario con id " + id + " no encontrado"
                ));
    }
}