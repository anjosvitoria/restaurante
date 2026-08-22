package com.anjosdev.restaurante.domain.entity;

import com.anjosdev.restaurante.domain.enums.StatusPedido;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "pedidos")
@Data
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_abertura") //igual na criação da tabela
    @CreationTimestamp     //faz a data ser preenchida quando a entidade for usada
    private LocalDateTime dataAbertura;

    @Column(name = "data_fechamento") //igual na criação da tabela
    private LocalDateTime dataFechamento;

    @Enumerated(EnumType.STRING)
    private StatusPedido status = StatusPedido.ABERTO;

    private String observacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mesa_id")
    private Mesa mesa;

}
