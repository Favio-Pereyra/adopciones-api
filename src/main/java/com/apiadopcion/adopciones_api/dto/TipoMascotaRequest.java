package com.apiadopcion.adopciones_api.dto;

import jakarta.validation.constraints.NotBlank;

public class TipoMascotaRequest {

    @NotBlank(message = "El nombre del tipo de mascota es obligatorio")
    private String nombre;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}