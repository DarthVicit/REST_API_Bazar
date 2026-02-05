package com.example.bazar_china.service;

import com.example.bazar_china.dto.ClienteDTO;
import com.example.bazar_china.model.Cliente;
import com.example.bazar_china.repository.IClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService implements IClienteService{
    @Autowired IClienteRepository clienteRepository;


    @Override
    public Cliente nuevoCliente(Cliente cliente) {
         Cliente clienteCreado=clienteRepository.save(cliente);
         return clienteCreado;
    }

    @Override
    public List<Cliente> traerTodosClientes() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente traerCliente(Long id_cliente) {
        return clienteRepository.findById(id_cliente).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    @Override
    public Cliente traerCliente(String nombre) {
        return null;
    }

    @Override
    public String eliminarCliente(Long id_cliente) {
        clienteRepository.deleteById(id_cliente);
        return "Cliente eliminado correctamente";
    }

    @Override
    public Cliente editarCliente(Long id, ClienteDTO cliente) {

        Cliente clienteEditar=this.traerCliente(id);

        clienteEditar.setNombre(cliente.getNombre());
        clienteEditar.setApellido(cliente.getApellido());
        clienteEditar.setDni(cliente.getDni());
        clienteEditar.setListaVentas(cliente.getListaVentas());

        clienteEditar.setId_cliente(id);



        return clienteRepository.save(clienteEditar);


    }
}
