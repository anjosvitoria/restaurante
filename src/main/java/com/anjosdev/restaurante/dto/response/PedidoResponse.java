package com.anjosdev.restaurante.dto.response;

import com.anjosdev.restaurante.domain.enums.StatusPedido;

import java.time.LocalDateTime;

public record PedidoResponse(
        Long id,
        LocalDateTime dataAbertura,
        LocalDateTime dataFechamento,
        StatusPedido status,
        Long mesaId
) {
}
