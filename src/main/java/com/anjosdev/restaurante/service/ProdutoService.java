package com.anjosdev.restaurante.service;

import com.anjosdev.restaurante.domain.entity.CategoriaProduto;
import com.anjosdev.restaurante.domain.entity.Produto;
import com.anjosdev.restaurante.dto.request.ProdutoRequest;
import com.anjosdev.restaurante.dto.response.ProdutoResponse;
import com.anjosdev.restaurante.repository.CategoriaProdutoRepository;
import com.anjosdev.restaurante.repository.ProdutoRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    public Page<ProdutoResponse> listar(Pageable peageble){
        return produtoRepository.findAll(peageble).map(ProdutoResponse::fromEntity);
    }

    public ProdutoResponse buscarPorId(Long id){
        Produto produto = buscarProdutoPorId(id);
        return ProdutoResponse.fromEntity(produto);
    }

    public ProdutoResponse atualizar(Long id , ProdutoRequest request){
        Produto produto = buscarProdutoPorId(id);
        CategoriaProduto categoriaProduto = buscarCategoriaPorId(request.categoriaId());
        request.preencher(produto, categoriaProduto);
        Produto produtoAtualizado = produtoRepository.save(produto);
        return ProdutoResponse.fromEntity(produtoAtualizado);
    }

    public void excluir(Long id){
        Produto produto = buscarProdutoPorId(id);
        produtoRepository.delete(produto);
    }

    private Produto buscarProdutoPorId(Long id){
        return produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("produto não encontrado"));
    }

    private CategoriaProduto buscarCategoriaPorId(Long id) {
        return categoriaRepository.findById(id).orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
    }

}
