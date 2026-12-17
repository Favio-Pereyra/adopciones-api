package com.apiadopcion.adopciones_api.repository;

import com.apiadopcion.adopciones_api.entity.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota, Long> {

    List<Mascota> findByDisponibleTrue();
}