package com.granbazar.bazar.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
@Table(name="venta")
public class Sale {
    @Id
    @Column(name="codigo_venta")
    @GeneratedValue (strategy = GenerationType.SEQUENCE)
    private Long saleCode;

    @Column(name="fecha_venta")
    private LocalDate saleDate;

    @Column(name="total")
    private Double total;



    @ManyToOne
    @JoinColumn(name="id_cliente")
    @JsonBackReference
    private Customer aCustomer;

    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("detalleVenta")
    private List<SaleDetail> saleDetails;

    @Column(name="activo", nullable = false)
    private Boolean active=true;

    @PrePersist
    public void prePersist() {
        if (active == null) {
            active = true;
        }
    }

}
