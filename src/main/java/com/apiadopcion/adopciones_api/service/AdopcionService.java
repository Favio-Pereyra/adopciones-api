package com.apiadopcion.adopciones_api.service;

import com.apiadopcion.adopciones_api.dto.AdopcionRequest;
import com.apiadopcion.adopciones_api.entity.Adopcion;
import com.apiadopcion.adopciones_api.entity.Mascota;
import com.apiadopcion.adopciones_api.entity.Usuario;
import com.apiadopcion.adopciones_api.exception.MascotaNoDisponibleException;
import com.apiadopcion.adopciones_api.repository.AdopcionRepository;
import com.apiadopcion.adopciones_api.repository.MascotaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdopcionService {

    private final AdopcionRepository adopcionRepository;
    private final MascotaRepository mascotaRepository;
    private final MascotaService mascotaService;
    private final UsuarioService usuarioService;

    public AdopcionService(
            AdopcionRepository adopcionRepository,
            MascotaRepository mascotaRepository,
            MascotaService mascotaService,
            UsuarioService usuarioService) {

        this.adopcionRepository = adopcionRepository;
        this.mascotaRepository = mascotaRepository;
        this.mascotaService = mascotaService;
        this.usuarioService = usuarioService;
    }

    @Transactional
    public Adopcion crear(AdopcionRequest request) {
        Mascota mascota = mascotaService.buscarPorId(
                request.getMascotaId()
        );

        Usuario usuario = usuarioService.buscarPorId(
                request.getUsuarioId()
        );

        if (!Boolean.TRUE.equals(mascota.getDisponible())) {
            throw new MascotaNoDisponibleException(mascota.getId());
        }

        Adopcion adopcion = new Adopcion(
                mascota,
                usuario,
                request.getFechaAdopcion()
        );

        mascota.setDisponible(false);

        mascotaRepository.save(mascota);

        return adopcionRepository.save(adopcion);
    }
}