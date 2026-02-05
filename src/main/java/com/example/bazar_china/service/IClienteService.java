package com.example.bazar_china.service;

import com.example.bazar_china.dto.ClienteDTO;
import com.example.bazar_china.model.Cliente;


import java.util.List;

public interface IClienteService {
    public Cliente nuevoCliente(Cliente cliente);
    public List<Cliente> traerTodosClientes();
    public Cliente traerCliente(Long id_Cliente);
    public Cliente traerCliente(String nombre);
    public String eliminarCliente(Long id_Cliente);
    public Cliente editarCliente (Long id, ClienteDTO Cliente);
}
