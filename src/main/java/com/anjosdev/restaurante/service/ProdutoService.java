package com.anjosdev.restaurante.service;

import com.anjosdev.restaurante.domain.entity.CategoriaProduto;
import com.anjosdev.restaurante.domain.entity.Produto;
import com.anjosdev.restaurante.dto.request.ProdutoRequest;
import com.anjosdev.restaurante.dto.response.ProdutoResponse;
import com.anjosdev.restaurante.repository.CategoriaProdutoRepository;
import com.anjosdev.restaurante.repository.ProdutoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final CategoriaProdutoRepository categoriaRepository;

    public ProdutoResponse cadastrar(ProdutoRequest request) {
        CategoriaProduto categoriaProduto = buscarCategoriaPorId(request.categoriaId());

        Produto produto = request.toEntity(categoriaProduto);

        Produto produtoSalvo = produtoRepository.save(produto);

        return ProdutoResponse.fromEntity(produtoSalvo);

    }

    private CategoriaProduto buscarCategoriaPorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
    }

}
