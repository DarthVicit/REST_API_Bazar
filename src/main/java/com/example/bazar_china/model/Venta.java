package com.example.bazar_china.model;

import com.example.bazar_china.dto.VentaDiaDTO;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;
//import com.example.bazar_china.model.Cliente;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Venta {
    @Id
    @GeneratedValue (strategy = GenerationType.SEQUENCE)
    Long codigo_venta;
    @Column(name="fecha_venta")
    LocalDate fecha_venta;
    @Column(name="total")
    Double total;
    @ManyToMany
    @JoinTable(name="venta_producto",
            joinColumns =@JoinColumn(name="venta_id"),
            inverseJoinColumns= @JoinColumn(name = "producto_id") )
    @JsonIgnoreProperties("listaVentas")
    //@JsonManagedReference
    List<Producto> listaProductos;


   @ManyToOne
    @JoinColumn(name="idCliente")
    @JsonBackReference
    Cliente unCliente;

}
