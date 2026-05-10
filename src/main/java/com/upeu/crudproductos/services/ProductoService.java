package com.upeu.crudproductos.services;
import com.upeu.crudproductos.models.Producto;

import java.util.List;

public interface ProductoService {
    public List<Producto> listarTodo();
    public Producto obtenerProducto(Long id);
    public Producto crearProducto(Producto producto);
    public Producto actualizarProducto(Producto producto);
    public Producto eliminarProducto(Producto producto);
    public Producto eliminarProductoHard(Producto producto);
}
