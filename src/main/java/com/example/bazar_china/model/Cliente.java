package com.example.bazar_china.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {
    @Id
    @GeneratedValue (strategy = GenerationType.SEQUENCE)
    @Column(name="id_cliente")
    Long id_cliente;
    String nombre;
    String apellido;
    String dni;
    @OneToMany(mappedBy = "unCliente")
    @JsonManagedReference
    List<Venta> listaVentas;

}
