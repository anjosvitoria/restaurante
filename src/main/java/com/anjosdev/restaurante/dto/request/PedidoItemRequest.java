package com.anjosdev.restaurante.dto.request;

import com.anjosdev.restaurante.domain.enums.StatusItemPedido;

import java.math.BigDecimal;

public record PedidoItemRequest(
        Long pedidoId,
        Long produtoId,
        Integer quantidade,
        BigDecimal precoUnitario,
        String observacao,
        StatusItemPedido status
) {
}
