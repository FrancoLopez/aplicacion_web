package com.example.bakery.controllers;

import com.example.bakery.entities.Producto;
import com.example.bakery.services.impl.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/productos") //ruta del controller
@CrossOrigin(origins = "http://localhost:4200")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    public ProductoController(ProductoService productoService){
        this.productoService = productoService;
    }

    //GET = listar todos los productos
    @GetMapping
    public List<Producto> listarProductos(){
        return productoService.listarProductos();
    }

    //GET = buscar por id
    @GetMapping("/{id}")
    public Optional<Producto> obtenerProducto(@PathVariable Long id){
        return productoService.buscarPorId(id);
    }

    //POST = crear producto
    @PostMapping
    public Producto crearProducto (@RequestBody Producto producto){
        return productoService.crearProducto(producto);
    }

    //PUT = Actualizar prod
    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Long id, @RequestBody Producto producto){
        producto.setId(id);
        return productoService.crearProducto(producto);
    }
}
