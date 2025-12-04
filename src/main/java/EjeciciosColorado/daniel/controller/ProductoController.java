package EjeciciosColorado.daniel.controller;
import EjeciciosColorado.daniel.service.ProductoService;
import EjeciciosColorado.daniel.model.Producto;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
@RestController
@RequestMapping("/productos")
public class ProductoController {
    @Autowired
    private ProductoService service;

    @PostMapping("/agregar")
    public Producto agregar(@RequestBody Producto p){ return service.agregar(p); }
    @GetMapping("/listar")
    public List<Producto> listar(){ return service.listar(); }
    @GetMapping("/buscar")
    public List<Producto> buscar(@RequestParam String categoria){return service.buscarPorCategoria(categoria);}
}
