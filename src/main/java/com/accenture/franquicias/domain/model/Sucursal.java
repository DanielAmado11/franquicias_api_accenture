// Sucursal.java
package com.accenture.franquicias.domain.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("sucursal")
public class Sucursal {
    @Id
    private String id;
    private String nombre;
    private String franquiciaId; // R2DBC usa snake_case → camelCase automáticamente
}