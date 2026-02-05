package com.example.bazar_china.service;

import com.example.bazar_china.dto.ProductoDTO;
import com.example.bazar_china.model.Producto;
import com.example.bazar_china.repository.IProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductoService implements IProductoService{

    @Autowired
    IProductoRepository productoRepository;

    @Override
    public Producto nuevoProducto(Producto producto) {
        Producto productoNuevo=productoRepository.save(producto);
        return productoNuevo;
    }

    @Override
    public List<Producto> traerTodosProductos() {
        return productoRepository.findAll();
    }

    @Override
    public Producto traerProducto(Long codigo_producto) {
        return productoRepository.findById(codigo_producto).orElse(null);
    }

    @Override
    public Producto traerProducto(String nombre) {
        return null;
    }

    @Override
    public String eliminarProducto(Long codigo_producto) {
        productoRepository.deleteById(codigo_producto);
        return "Producto eliminado correctamente";
    }

    @Override
    public Producto editarProducto(Long id, ProductoDTO producto) {

        Producto productoEditar=productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

      //  productoEditar.setVent(producto.getVent());
        productoEditar.setNombre(producto.getNombre());
        productoEditar.setMarca(producto.getMarca());
        productoEditar.setCantidad_disponible(producto.getCantidad_disponible());
        productoEditar.setCosto(producto.getCosto());
        productoEditar.setCodigo_producto(id);

        return productoRepository.save(productoEditar);



    }

    @Override
    public List<Producto> traerFaltaStock() {
        return productoRepository.faltaStock();
    }

    @Override
    public List<Producto> traerProductosPorVenta(Long codigo_venta) {

        return productoRepository.traerProductoVenta(codigo_venta);
    }


}
