package com.example.bazar_china.repository;

import com.example.bazar_china.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface IProductoRepository extends JpaRepository<Producto,Long> {
@Query("SELECT p FROM Producto p WHERE p.cantidad_disponible<5" )
    List<Producto> faltaStock();
@Query("SELECT v.listaProductos FROM Venta v WHERE v.codigo_venta= :codigo_venta")
    List<Producto> traerProductoVenta(@Param("codigo_venta") Long codigo_venta);


}
