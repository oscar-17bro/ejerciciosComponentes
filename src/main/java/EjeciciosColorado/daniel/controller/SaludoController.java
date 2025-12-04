package EjeciciosColorado.daniel.controller;
import EjeciciosColorado.daniel.service.SaludoService;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
@RestController
@RequestMapping("/saludo")
public class SaludoController {
    @Autowired
    private SaludoService service;
    @GetMapping
    public String saludar(@RequestParam String nombre){ return service.saludar(nombre); }
}
