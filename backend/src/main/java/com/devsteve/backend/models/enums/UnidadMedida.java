package com.devsteve.backend.models.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum UnidadMedida {
    UNIDAD("unidad"),
    KILOGRAMO("kg"),
    LIBRA("lb"),
    GRAMO("gr"),
    LITRO("lt"),
    MILILITRO("ml"),
    DOCENA("docena"),
    PAQUETE("paquete");

    private final String descripcion;

    UnidadMedida(String descripcion) {
        this.descripcion = descripcion;
    }

    @JsonValue
    public String getDescripcion() {
        return descripcion;
    }
}
