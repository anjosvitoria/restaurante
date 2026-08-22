package com.anjosdev.restaurante.domain.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "fechamentos_contas")
@Data
public class FechamentoConta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedidos_id")
    private Pedido pedido;

    private BigDecimal subtotal;

    @Column(name = "taxa_servico")
    private BigDecimal taxaServico = BigDecimal.ZERO;

    private BigDecimal desconto = BigDecimal.ZERO;

    private BigDecimal total;

    @Column(name = "data_fechamento")
    @CreationTimestamp
    private LocalDateTime dataFechamento = LocalDateTime.now();
}
