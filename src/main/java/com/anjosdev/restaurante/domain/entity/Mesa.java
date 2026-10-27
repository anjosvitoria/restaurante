package com.anjosdev.restaurante.domain.entity;

import com.anjosdev.restaurante.domain.enums.StatusMesa;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "mesas")
@Data
public class Mesa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero")
    private Integer numero;

    private String descricao;

    @Enumerated(EnumType.STRING)
    private StatusMesa status = StatusMesa.LIVRE;

}
