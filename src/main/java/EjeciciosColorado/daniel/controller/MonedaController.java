package EjeciciosColorado.daniel.controller;
import EjeciciosColorado.daniel.service.MonedaService;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
@RestController
@RequestMapping("/moneda")
public class MonedaController {
    @Autowired
    private MonedaService service;
    @GetMapping("/convertir")
    public double convertir(@RequestParam double usd){return service.convertir(usd);}
}
