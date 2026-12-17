package com.apiadopcion.adopciones_api.service;

import com.apiadopcion.adopciones_api.dto.MascotaRequest;
import com.apiadopcion.adopciones_api.entity.Mascota;
import com.apiadopcion.adopciones_api.entity.TipoMascota;
import com.apiadopcion.adopciones_api.repository.MascotaRepository;
import com.apiadopcion.adopciones_api.repository.TipoMascotaRepository;
import org.springframework.stereotype.Service;
import com.apiadopcion.adopciones_api.exception.RecursoNoEncontradoException;

import java.util.List;

@Service
public class MascotaService {

    private final MascotaRepository mascotaRepository;
    private final TipoMascotaRepository tipoMascotaRepository;

    public MascotaService(MascotaRepository mascotaRepository,
                          TipoMascotaRepository tipoMascotaRepository) {
        this.mascotaRepository = mascotaRepository;
        this.tipoMascotaRepository = tipoMascotaRepository;
    }

    public Mascota crear(MascotaRequest request) {
        TipoMascota tipoMascota = buscarTipo(request.getTipoMascotaId());

        Boolean disponible = request.getDisponible() != null
                ? request.getDisponible()
                : true;

        Mascota mascota = new Mascota(
                request.getNombre(),
                tipoMascota,
                request.getEdad(),
                disponible
        );

        return mascotaRepository.save(mascota);
    }

    public List<Mascota> listarDisponibles() {
        return mascotaRepository.findByDisponibleTrue();
    }

    public Mascota actualizar(Long id, MascotaRequest request) {
        Mascota mascota = buscarPorId(id);
        TipoMascota tipoMascota = buscarTipo(request.getTipoMascotaId());

        mascota.setNombre(request.getNombre());
        mascota.setTipoMascota(tipoMascota);
        mascota.setEdad(request.getEdad());
        mascota.setDisponible(request.getDisponible());

        return mascotaRepository.save(mascota);
    }

    public void eliminar(Long id) {
        Mascota mascota = buscarPorId(id);
        mascotaRepository.delete(mascota);
    }

    public Mascota buscarPorId(Long id) {
        return mascotaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Mascota con id " + id + " no encontrada"
                ));
    }

    private TipoMascota buscarTipo(Long id) {
        return tipoMascotaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Tipo de mascota con id " + id + " no encontrado"
                ));
    }
}