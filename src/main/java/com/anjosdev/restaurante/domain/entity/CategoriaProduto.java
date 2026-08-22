package com.anjosdev.restaurante.domain.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "categorias_produto")
@Data
public class CategoriaProduto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private Boolean ativo = true;

}
