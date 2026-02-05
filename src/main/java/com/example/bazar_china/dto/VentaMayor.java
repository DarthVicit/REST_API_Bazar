package com.example.bazar_china.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class VentaMayor {
    private Long codigo_venta;
    private Double total;
    private Long cantidadProductos;
    private String nombreCliente;
    private String apellidoCliente;

    public VentaMayor(Long codigo_venta, Double total, Long cantidadProductos, String nombreCliente, String apellidoCliente) {
        this.codigo_venta = codigo_venta;
        this.total = total;
        this.cantidadProductos = cantidadProductos;
        this.nombreCliente = nombreCliente;
        this.apellidoCliente = apellidoCliente;
    }
}
