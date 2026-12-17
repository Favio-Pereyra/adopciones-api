package com.apiadopcion.adopciones_api.exception;

public class MascotaNoDisponibleException extends RuntimeException {

    public MascotaNoDisponibleException(Long mascotaId) {
        super("La mascota con id " + mascotaId
                + " no está disponible para adopción");
    }
}