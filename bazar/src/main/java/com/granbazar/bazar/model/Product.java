package com.granbazar.bazar.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="producto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Product {
    @Id
    @GeneratedValue(strategy=GenerationType.SEQUENCE)
    @Column(name="codigo_producto")
    Long productId;
    @Column(name="nombre")
    String name;
    @Column(name="marca")
    String brand;
    @Column(name="costo")
    Double cost;
    @Column(name="cantidad_disponible")
    Double availableQuantity;
    @Column(name="activo", nullable = false)
    private Boolean active=true;

    @PrePersist
    public void prePersist() {
        if (active == null) {
            active = true;
        }
    }

}
