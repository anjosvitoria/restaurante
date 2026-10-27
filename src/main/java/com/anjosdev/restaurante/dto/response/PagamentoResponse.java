package com.anjosdev.restaurante.dto.response;

import com.anjosdev.restaurante.domain.enums.FormaPagamento;
import com.anjosdev.restaurante.domain.enums.StatusPagamento;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PagamentoResponse(
        Long id,
        Long pedidoId,
        BigDecimal valor,
        FormaPagamento formaPagamento,
        StatusPagamento status,
        String codigoTransacaoExterna,
        LocalDateTime dataPagamento,
        LocalDateTime criadoEm
) {
}
