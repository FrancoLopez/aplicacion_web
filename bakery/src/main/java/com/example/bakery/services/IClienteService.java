package com.example.bakery.services;

import com.example.bakery.entities.Cliente;
import com.example.bakery.entities.Pedido;

import java.util.List;

public interface IClienteService {
    Cliente crearCliente(Cliente cliente);

    Cliente editarDireccion(Long id, String nuevaDireccion);

    List<Pedido> listarPedidosDeCliente(Long id);

    List<Cliente> listarClientes();
}
