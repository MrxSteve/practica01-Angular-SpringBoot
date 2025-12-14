package com.devsteve.backend.models.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoManejoStock {
    POR_PRODUCTO("Por producto"),
    POR_PRESENTACION("Por presentacion");

    private final String descripcion;

    TipoManejoStock(String descripcion) {
        this.descripcion = descripcion;
    }

    @JsonValue
    public String getDescripcion() {
        return descripcion;
    }

}
