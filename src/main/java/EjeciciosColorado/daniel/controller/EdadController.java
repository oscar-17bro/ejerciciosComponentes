package EjeciciosColorado.daniel.controller;
import EjeciciosColorado.daniel.service.EdadService;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
@RestController
@RequestMapping("/edad")
public class EdadController {
    @Autowired
    private EdadService service;
    @GetMapping
    public String validar(@RequestParam String nombre,@RequestParam int edad){
        return service.validar(nombre,edad);
    }
}
