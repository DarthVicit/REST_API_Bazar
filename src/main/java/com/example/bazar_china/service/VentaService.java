package com.example.bazar_china.service;

import com.example.bazar_china.dto.VentaDTO;
import com.example.bazar_china.dto.VentaDiaDTO;
import com.example.bazar_china.dto.VentaMaximaDTO;
import com.example.bazar_china.model.Venta;
import com.example.bazar_china.repository.IVentaRepository;
import org.hibernate.bytecode.enhance.VersionMismatchException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class VentaService implements IVentaService {
    @Autowired
    IVentaRepository ventaRepository;

    @Override
    public Venta nuevoVenta(Venta venta) {
        return ventaRepository.save(venta);
    }

    @Override
    public List<Venta> traerTodasVentas() {
        return ventaRepository.findAll();
    }

    @Override
    public Venta traerVenta(Long id_Venta) {
        return ventaRepository.findById(id_Venta)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
    }

    @Override
    public Venta traerVenta(String nombre) {
        return null;
    }

    @Override
    public String eliminarVenta(Long id_Venta) {
        ventaRepository.deleteById(id_Venta);
        return "Venta eliminada correctamente";
    }

    @Override
    public Venta editarVenta(Long id, VentaDTO venta) {
        Venta ventaEditar=this.traerVenta(id);

        ventaEditar.setCodigo_venta(id);
        ventaEditar.setFecha_venta(venta.getFecha_venta());
        ventaEditar.setTotal(venta.getTotal());
        ventaEditar.setUnCliente(venta.getUnCliente());
        ventaEditar.setListaProductos(venta.getListaProductos());


        return ventaRepository.save(ventaEditar);
    }

    @Override
    public VentaDiaDTO ventasDiaYSumatoria(String fecha) {
        LocalDate date =LocalDate.parse(fecha);

        return ventaRepository.ventasDiaYSumatoria(date);
        //System.out.println(ventaDia.size());
      //  System.out.println("sumatoria: "+ventaDia.getSumatoria());
      //  System.out.println("cantidad: "+ventaDia.getCantidadVentas());
       //return ventaDia;
        // return ventaDia;
      //  System.out.println("termina");
    }

    @Override
    public VentaMaximaDTO traeVentaMaxima() {
        List<Object[]> fila= ventaRepository.ventaMaxima();
        VentaMaximaDTO ventaMax=new VentaMaximaDTO(fila.get(0));
        return ventaMax;
    }


}
