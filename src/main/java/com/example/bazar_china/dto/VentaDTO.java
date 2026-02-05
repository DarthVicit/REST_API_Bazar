package com.example.bazar_china.dto;

import com.example.bazar_china.model.Cliente;
import com.example.bazar_china.model.Producto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VentaDTO {

    LocalDate fecha_venta;
    Double total;
    List<Producto> listaProductos;
    Cliente unCliente;
}
