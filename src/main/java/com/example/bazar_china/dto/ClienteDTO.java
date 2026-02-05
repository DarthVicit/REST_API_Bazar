package com.example.bazar_china.dto;

import com.example.bazar_china.model.Venta;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClienteDTO {

    String nombre;
    String apellido;
    String dni;
    List<Venta> listaVentas;
}
