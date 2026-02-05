package com.example.bazar_china.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class VentaMaximaDTO {
    private Long codigo_venta;
    private Double total;
    private Long cantidadProductos;
    private String nombreCliente;
    private String apellidoCliente;

    public VentaMaximaDTO(Object[] fila) {
        this.codigo_venta = ((Number) fila[0]).longValue();
        this.total = ((Number) fila[1]).doubleValue();
        this.cantidadProductos = ((Number) fila[2]).longValue();
        this.nombreCliente = (String) fila[3];
        this.apellidoCliente = (String) fila[4];
    }
}
