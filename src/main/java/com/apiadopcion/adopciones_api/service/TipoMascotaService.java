package com.apiadopcion.adopciones_api.service;

import com.apiadopcion.adopciones_api.dto.TipoMascotaRequest;
import com.apiadopcion.adopciones_api.entity.TipoMascota;
import com.apiadopcion.adopciones_api.repository.TipoMascotaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoMascotaService {

    private final TipoMascotaRepository tipoMascotaRepository;

    public TipoMascotaService(TipoMascotaRepository tipoMascotaRepository) {
        this.tipoMascotaRepository = tipoMascotaRepository;
    }

    public TipoMascota crear(TipoMascotaRequest request) {
        TipoMascota tipoMascota = new TipoMascota(request.getNombre());
        return tipoMascotaRepository.save(tipoMascota);
    }

    public List<TipoMascota> listar() {
        return tipoMascotaRepository.findAll();
    }
}