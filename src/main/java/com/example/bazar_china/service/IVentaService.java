package com.example.bazar_china.service;

import com.example.bazar_china.dto.VentaDTO;
import com.example.bazar_china.dto.VentaDiaDTO;
import com.example.bazar_china.dto.VentaMaximaDTO;
import com.example.bazar_china.model.Venta;

import java.time.LocalDate;
import java.util.List;

public interface IVentaService {
    public Venta nuevoVenta(Venta venta);
    public List<Venta> traerTodasVentas();
    public Venta traerVenta(Long id_Venta);
    public Venta traerVenta(String nombre);
    public String eliminarVenta(Long id_Venta);
    public Venta editarVenta (Long id, VentaDTO venta);
    public VentaDiaDTO ventasDiaYSumatoria (String fecha);
    public VentaMaximaDTO traeVentaMaxima ();
}
