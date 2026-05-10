package com.upeu.crudproductos.services;
import com.upeu.crudproductos.models.Producto;
import com.upeu.crudproductos.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Primary
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService{

    private final ProductoRepository productoRepository;

    @Override
    public List<Producto> listarTodo() {
        return (List<Producto>) productoRepository.findAll();
    }

    @Override
    public Producto obtenerProducto(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    @Override
    public Producto crearProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    public Producto actualizarProducto(Producto producto) {
        Producto productoDB=obtenerProducto(producto.getId());
        if(productoDB==null){
            return null;
        }
        productoDB.setNombre(producto.getNombre());
        productoDB.setDescripcion(producto.getDescripcion());
        productoDB.setCantidad(producto.getCantidad());
        productoDB.setPrecio(producto.getPrecio());
        productoDB.setDisponible(producto.getDisponible());
        return productoRepository.save(productoDB);
    }

    @Override
    public Producto eliminarProducto(Producto producto) {
        Producto productoDB=obtenerProducto(producto.getId());
        if(productoDB==null){
            return null;
        }
        productoDB.setDisponible(false);
        return productoRepository.save(productoDB);
    }

    public Producto eliminarProductoHard(Producto producto){
        productoRepository.delete(producto);
        return producto;
    }
}
