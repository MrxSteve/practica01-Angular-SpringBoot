package com.devsteve.backend.models.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoPromocion {
    CANTIDAD_PRECIO_FIJO("Cantidad x precio fijo"),
    DESCUENTO_PORCENTUAL("Descuento porcentual"),
    DESCUENTO_FIJO("Descuento fijo por unidad"),
    LLEVA_X_PAGA_Y("Lleva X paga Y"),
    PRECIO_ESCALONADO("Precio escalonado por cantidad");

    private final String descripcion;

    TipoPromocion(String descripcion) {
        this.descripcion = descripcion;
    }

    @JsonValue
    public String getDescripcion() {
        return descripcion;
    }
}
