package com.granbazar.bazar.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="producto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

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

}
