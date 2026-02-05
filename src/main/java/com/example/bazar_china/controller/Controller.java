package com.example.bazar_china.controller;

import com.example.bazar_china.dto.*;
import com.example.bazar_china.model.Cliente;
import com.example.bazar_china.model.Producto;
import com.example.bazar_china.model.Venta;
import com.example.bazar_china.service.IClienteService;
import com.example.bazar_china.service.IProductoService;
import com.example.bazar_china.service.IVentaService;
import jakarta.servlet.ServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/")
public class Controller {
@Autowired
    IClienteService clienteService;
@Autowired
    IProductoService productoService;
@Autowired
    IVentaService ventaService;

    @PostMapping("productos/crear")
    public Producto nuevoProducto(@RequestBody Producto nuevoProducto){
     return productoService.nuevoProducto(nuevoProducto);
    }

    @GetMapping("productos")
    public List<Producto> traerProductos(){
        return productoService.traerTodosProductos();
    }

    @GetMapping("productos/{codigo_producto}")
    public Producto traerProducto(@PathVariable Long codigo_producto){
        return productoService.traerProducto(codigo_producto);
    }

    @DeleteMapping("productos/eliminar/{codigo_producto}")
    public String eliminarProducto(@PathVariable Long codigo_producto){
        return productoService.eliminarProducto(codigo_producto);
    }

     @PutMapping("productos/editar/{codigo_producto}")
     public Producto editarProducto(@PathVariable Long codigo_producto, @RequestBody ProductoDTO producto){
        return productoService.editarProducto(codigo_producto,producto);
     }

     @GetMapping("productos/falta_stock")
     public List<Producto> faltaStock (){
        return productoService.traerFaltaStock();
     }

    @PostMapping("clientes/crear")
    public Cliente nuevo(@RequestBody Cliente cli){
        return clienteService.nuevoCliente(cli);
    }

    @GetMapping("clientes")
    public List<Cliente> traerClientes(){
    return clienteService.traerTodosClientes();
    }

    @GetMapping("clientes/{id_cliente}")
    public Cliente traerCliente(@PathVariable Long id_cliente){
        return  clienteService.traerCliente(id_cliente);
    }

    @DeleteMapping("clientes/eliminar/{id_cliente}")
    public String eliminarCliente(@PathVariable Long id_cliente){
        return clienteService.eliminarCliente(id_cliente);
    }

    @PutMapping("clientes/editar/{id_cliente}")
    public Cliente editarCliente(@PathVariable Long id_cliente, @RequestBody ClienteDTO cliente, ServletRequest servletRequest){
        return clienteService.editarCliente(id_cliente,cliente);
    }

    @PostMapping("ventas/crear")
    public Venta nuevaVenta(@RequestBody Venta nuevaVenta){
        return ventaService.nuevoVenta(nuevaVenta);
    }

    @GetMapping ("ventas")
    public List<Venta> traerVentas(){
        return  ventaService.traerTodasVentas();
    }

    @GetMapping("ventas/{codigo_venta}")
    public Venta traerVenta(@PathVariable Long codigo_venta){
        return ventaService.traerVenta(codigo_venta);
    }

    @DeleteMapping ("ventas/eliminar/{codigo_venta}")
    public String eliminarVenta (@PathVariable Long codigo_venta){
        return ventaService.eliminarVenta(codigo_venta);
    }

    @PutMapping ("ventas/editar/{codigo_venta}")
    public  Venta editarVenta (@PathVariable Long codigo_venta, @RequestBody VentaDTO venta){
        return ventaService.editarVenta(codigo_venta,venta);
    }

    @GetMapping("ventas/productos/{codigo_venta}")
    public List<Producto> traerProductosPorVenta(@PathVariable Long codigo_venta){
        return productoService.traerProductosPorVenta(codigo_venta);
    }

    @GetMapping("ventas/dia/{fecha}")
    public VentaDiaDTO traerSumatoriaYVentas(/*@RequestParam(name = "fecha", required = true)*/ @PathVariable String fecha){
        return ventaService.ventasDiaYSumatoria(fecha);
    }

    @GetMapping("ventas/dia/mayor_venta")
    public VentaMaximaDTO traerVentaMaxima(){
        return ventaService.traeVentaMaxima();
    }





}
