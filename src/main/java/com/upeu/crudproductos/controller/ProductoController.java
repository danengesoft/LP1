package com.upeu.crudproductos.controller;

import com.upeu.crudproductos.models.Producto;
import com.upeu.crudproductos.services.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService service;

    @GetMapping("/listar")
    public String listar(Model model){
        List<Producto> productos=service.listarTodo();
        model.addAttribute("productos",productos);
        return "listar_producto";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioRegistro(Model model){
        model.addAttribute("producto",new Producto());
        return "crear_producto";
    }
    @PostMapping("/guardar")
    public String guardarProducto(@ModelAttribute("producto") Producto producto){
        if(producto.getCreated()==null){
          producto.setCreated(new Date());
        }
        service.crearProducto(producto);
        return "redirect:/productos/listar";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model) {
        Producto producto = service.obtenerProducto(id);
        model.addAttribute("producto", producto);
        return "crear_producto";
    }

    @GetMapping("/eliminar/{producto}")
    public String eliminar(@PathVariable("producto") Producto producto) {
        service.eliminarProducto(producto);
        return "redirect:/productos/listar";
    }

}

