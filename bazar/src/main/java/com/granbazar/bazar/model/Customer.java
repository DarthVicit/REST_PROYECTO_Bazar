package com.granbazar.bazar.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name="cliente")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class Customer {
    @Id
    @Column(name="id_cliente")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long idClient;
    @Column(name="nombre")
    private String name;
    @Column(name="apellido")
    private  String lastName;
    @Column(name="dni")
    private  String dni;
    @OneToMany(mappedBy = "aCustomer")
    @JsonManagedReference
    private List<Sale> sales;
    @Column(name="activo", nullable = false)
    private Boolean active=true;
    @PrePersist
    public void prePersist() {
        if (active == null) {
            active = true;
        }
    }



}
