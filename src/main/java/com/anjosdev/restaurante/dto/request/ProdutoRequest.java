package com.anjosdev.restaurante.dto.request;

import com.anjosdev.restaurante.domain.entity.CategoriaProduto;
import com.anjosdev.restaurante.domain.entity.Produto;

import java.math.BigDecimal;

public record ProdutoRequest(
        Long categoriaId,
        String nome,
        BigDecimal preco,
        Boolean disponivel,
        Integer tempoPreparoMinutos
) {

    public Produto toEntity(CategoriaProduto categoria) {
        Produto produto = new Produto();
        preencher(produto, categoria);
        return produto;
    }

    private void preencher(Produto produto, CategoriaProduto categoriaProduto){
        produto.setNome(nome);
        produto.setPreco(preco);
        produto.setDisponivel(disponivel != null ? disponivel : true);
        produto.setTempoPreparoMinutos(tempoPreparoMinutos);
        produto.setCategoria(categoriaProduto);
    }
}
