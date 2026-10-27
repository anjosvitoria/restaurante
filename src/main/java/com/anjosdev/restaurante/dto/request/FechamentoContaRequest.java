package com.anjosdev.restaurante.dto.request;

import java.math.BigDecimal;

public record FechamentoContaRequest(
        Long pedidoId,
        BigDecimal subtotal,
        BigDecimal taxaServico,
        BigDecimal desconto,
        BigDecimal total
) {
}
