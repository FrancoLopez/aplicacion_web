package com.example.bakery.services.impl;

import com.example.bakery.entities.Producto;
import com.example.bakery.repositories.IProductoRepository;
import com.example.bakery.services.IClienteService;
import com.example.bakery.services.IProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService implements IProductoService {
    @Autowired
    private IProductoRepository productoRepository;

    //constructor para crear el servicio
    public ProductoService(IProductoRepository productoRepository){
        this.productoRepository = productoRepository;
    }

    //crear o actualizar un producto
    public Producto crearProducto(Producto producto){
        return productoRepository.save(producto);
    }

    //Listar todos los productos
    public List<Producto>listarProductos(){
        return productoRepository.findAll();
    }

    //Buscar por id
    public Optional<Producto> buscarPorId(Long id){
        return productoRepository.findById(id);

    }

    //Eliminar producto por id
    public void eliminarProducto(Long id){
        productoRepository.deleteById(id);
    }
}
