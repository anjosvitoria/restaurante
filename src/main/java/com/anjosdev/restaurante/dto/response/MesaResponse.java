package com.anjosdev.restaurante.dto.response;

import com.anjosdev.restaurante.domain.enums.StatusMesa;

public record MesaResponse(
        Long id,
        Integer numero,
        String descricao,
        StatusMesa status
) {
}
