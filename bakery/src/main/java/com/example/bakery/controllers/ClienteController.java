package com.example.bakery.controllers;

import com.example.bakery.entities.Cliente;
import com.example.bakery.entities.Pedido;
import com.example.bakery.services.IClienteService;
import com.example.bakery.services.impl.ClienteService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Cliente")
@Slf4j
@CrossOrigin(origins = "http://localhost:4200")
public class ClienteController {

    @Autowired
    private IClienteService clienteService;

    public ClienteController (ClienteService clienteService){
        this.clienteService = clienteService;
    }


    @GetMapping
    public List<Cliente> listarCliente(){
        return clienteService.listarClientes();
    }

    @PostMapping
    public Cliente crearCliente(@RequestBody Cliente cliente){
        return clienteService.crearCliente(cliente);
    }

    @PutMapping("/{id}/direccion")
    public Cliente editarDireccion(@PathVariable Long id, @RequestBody String nuevaDireccion){
        return clienteService.editarDireccion(id, nuevaDireccion);
    }

    @GetMapping("/{id}/pedidos")
    public List<Pedido> historialPedidos(@PathVariable Long id){
        return clienteService.listarPedidosDeCliente(id);
    }



}
