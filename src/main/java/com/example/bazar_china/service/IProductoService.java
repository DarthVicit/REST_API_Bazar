package com.example.bazar_china.service;


import com.example.bazar_china.dto.ProductoDTO;
import com.example.bazar_china.model.Producto;

import java.util.List;

public interface IProductoService {

    public Producto nuevoProducto(Producto producto);
    public List<Producto> traerTodosProductos();
    public Producto traerProducto(Long codigo_producto);
    public Producto traerProducto(String nombre);
    public String eliminarProducto(Long codigo_producto);
    public Producto editarProducto (Long id, ProductoDTO producto);
    public List<Producto> traerFaltaStock();
    public List<Producto> traerProductosPorVenta(Long codigo_venta);




}
