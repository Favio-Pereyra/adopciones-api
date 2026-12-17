package com.apiadopcion.adopciones_api.repository;

import com.apiadopcion.adopciones_api.entity.Adopcion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdopcionRepository extends JpaRepository<Adopcion, Long> {
}