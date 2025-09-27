package com.example.bakery.services.impl;

import com.example.bakery.entities.Cliente;
import com.example.bakery.entities.Pedido;
import com.example.bakery.repositories.IClienteRepository;
import com.example.bakery.services.IClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService implements IClienteService {
    @Autowired
    private IClienteRepository clienteRepository;

    public ClienteService(IClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }
    public  Cliente crearCliente(Cliente cliente){
        return clienteRepository.save(cliente);
    }
    public List<Cliente> listarClientes(){
        return clienteRepository.findAll();
    }

    public List<Pedido> listarPedidosDeCliente(Long clienteId){
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + clienteId));
        return cliente.getPedidos();
    }





    public Cliente editarDireccion(Long id, String nuevaDireccion) {
        Cliente cliente = clienteRepository.getById(id);
        cliente.setDireccion(nuevaDireccion);
        return clienteRepository.save(cliente);
    }



}
