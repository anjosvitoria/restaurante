package com.anjosdev.restaurante.dto.request;

import com.anjosdev.restaurante.domain.enums.StatusMesa;

public record MesaRequest(
        Integer numero,
        String descricao,
        StatusMesa status
) {
}
