package com.example.bazar_china.repository;

import com.example.bazar_china.dto.VentaDiaDTO;
import com.example.bazar_china.dto.VentaMaximaDTO;
import com.example.bazar_china.model.Producto;
import com.example.bazar_china.model.Venta;
import org.springframework.cglib.core.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.bazar_china.dto.VentaDiaDTO;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IVentaRepository extends JpaRepository<Venta,Long> {

    @Query("SELECT NEW com.example.bazar_china.dto.VentaDiaDTO(SUM(v.total), COUNT(v)) " +
            "FROM Venta v WHERE v.fecha_venta = :fecha")
    VentaDiaDTO ventasDiaYSumatoria(@Param("fecha") LocalDate fecha);

    @Query(value = "SELECT " +
            "  v.codigo_venta, " +
            "  v.total, " +
            "  COUNT(p.codigo_producto) as cantidad_productos, " +
            "  c.nombre, " +
            "  c.apellido " +
            "FROM venta v " +
            "LEFT JOIN venta_producto vp ON v.codigo_venta = vp.venta_id " +
            "LEFT JOIN producto p ON vp.producto_id = p.codigo_producto " +
            "LEFT JOIN cliente c ON v.id_cliente = c.id_cliente " +
            "WHERE v.total = (SELECT MAX(total) FROM venta) " +
            "GROUP BY v.codigo_venta, v.total, c.nombre, c.apellido " +
            "LIMIT 1",
            nativeQuery = true)
    List<Object[]> ventaMaxima();









}
