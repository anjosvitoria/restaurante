package com.anjosdev.restaurante.domain.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "produtos")
@Data
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categorias_id")
    private CategoriaProduto categoria;

    private String nome;

    private BigDecimal preco;

    private Boolean disponivel = true;

    //mesmo nome do schema do banco de dados
    @Column(name = "tempo_preparo_minutos")
    private Integer tempoPreparoMinutos;

    @ManyToOne(fetch = FetchType.LAZY)
    @Column(name = "criado_em")
    @CreationTimestamp
    private LocalDateTime criadoEm;

    @Column(name = "atualizado_em")
    @UpdateTimestamp
    private LocalDateTime atualizadoEm;

}
