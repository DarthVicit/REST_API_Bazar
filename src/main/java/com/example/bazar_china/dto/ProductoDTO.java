package com.example.bazar_china.dto;

import com.example.bazar_china.model.Venta;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDTO {
    String nombre;
    String marca;
    Double costo;
    Double cantidad_disponible;
    private Venta vent;
}
