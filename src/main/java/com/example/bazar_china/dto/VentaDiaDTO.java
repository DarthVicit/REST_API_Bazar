package com.example.bazar_china.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
//@AllArgsConstructor
public class VentaDiaDTO {
    private Double sumatoria;
    private Long cantidadVentas;

    public VentaDiaDTO(Double sumatoria, Long cantidadVentas) {
        this.sumatoria = sumatoria != null ? sumatoria : 0.0;
        this.cantidadVentas = cantidadVentas != null ? cantidadVentas : 0L;
    }


}
