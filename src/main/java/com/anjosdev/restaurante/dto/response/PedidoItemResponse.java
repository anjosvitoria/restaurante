package com.anjosdev.restaurante.dto.response;

import com.anjosdev.restaurante.domain.enums.StatusItemPedido;

import java.math.BigDecimal;

public record PedidoItemResponse(
        Long id,
        Long pedidoId,
        Long produtoId,
        Integer quantidade,
        BigDecimal precoUnitario,
        String observacao,
        StatusItemPedido status
) {
}
