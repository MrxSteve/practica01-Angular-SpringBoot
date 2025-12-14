package com.devsteve.backend.services.catalogo;

import com.devsteve.backend.models.dto.request.CategoriaRequest;
import com.devsteve.backend.models.dto.response.CategoriaResponse;
import com.devsteve.backend.services.base.BaseServiceCrud;

import java.util.Optional;

public interface ICategoriaService extends BaseServiceCrud<CategoriaResponse, CategoriaRequest, CategoriaRequest> {
    Optional<CategoriaResponse> buscarPorNombre(String nombre);
}
