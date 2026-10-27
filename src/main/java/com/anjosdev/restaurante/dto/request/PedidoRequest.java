package com.anjosdev.restaurante.dto.request;

import com.anjosdev.restaurante.domain.enums.StatusPedido;

public record PedidoRequest(
        Long mesaId,
        StatusPedido status
) {
}
