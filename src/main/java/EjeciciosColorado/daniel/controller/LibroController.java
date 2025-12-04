package EjeciciosColorado.daniel.controller;
import EjeciciosColorado.daniel.service.LibroService;
import EjeciciosColorado.daniel.model.Libro;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
@RestController
@RequestMapping("/libros")
public class LibroController {
    @Autowired
    private LibroService service;
    @PostMapping("/agregar")
    public Libro agregar(@RequestBody Libro l){return service.agregar(l);}
    @GetMapping("/buscar")
    public List<Libro> buscar(@RequestParam String autor){return service.buscarPorAutor(autor);}
}
