package com.accenture.franquicias.domain.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("producto")
public class Producto {

    @Id
    private String id;
    private String nombre;
    private Integer stock;
    private String sucursalId;
}