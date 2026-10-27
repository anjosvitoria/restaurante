package com.anjosdev.restaurante.dto.response;

import com.anjosdev.restaurante.domain.entity.Produto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProdutoResponse(
        Long id,
        Long categoriaId,
        String nome,
        BigDecimal preco,
        Boolean disponivel,
        Integer tempoPreparoMinutos,
        LocalDateTime criadoEm,
        LocalDateTime atualizadoEm
) {

    public static ProdutoResponse fromEntity(Produto produto){
        return new ProdutoResponse(
                produto.getId(),
                produto.getCategoria().getId(),
                produto.getCategoria().getNome(),
                produto.getPreco(),
                produto.getDisponivel(),
                produto.getTempoPreparoMinutos(),
                produto.getCriadoEm(),
                produto.getAtualizadoEm()
        );
    }
}
