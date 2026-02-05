package com.example.bazar_china.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Producto {
    @Id
    @GeneratedValue(strategy=GenerationType.SEQUENCE)
    private Long codigo_producto;
    String nombre;
    String marca;
    Double costo;
    Double cantidad_disponible;
    @ManyToMany(mappedBy = "listaProductos")
    //@JoinColumn(name="idVenta")
   // @JsonBackReference
    @JsonIgnoreProperties("listaProductos")
    private List<Venta> listaVentas;

}
