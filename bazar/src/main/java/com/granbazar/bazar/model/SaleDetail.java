package com.granbazar.bazar.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "detalle_venta")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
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
