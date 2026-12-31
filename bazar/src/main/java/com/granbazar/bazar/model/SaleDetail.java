package com.granbazar.bazar.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "detalle_venta")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString

public class SaleDetail {

    @Id
    @GeneratedValue (strategy = GenerationType.SEQUENCE)
    @Column(name="id_detalle_venta")
    private Long idSaleDetail;
    @Column(name="cantidad_productos")
    private Double quantityProducts;
    @Column(name="precio_unitario")
    private Double unitPrice;


    @ManyToOne
    @JoinColumn(name="codigo_venta")
    @JsonIgnore
    private Sale sale;

    @ManyToOne
    @JoinColumn (name="codigo_producto")
    private Product product;


}
