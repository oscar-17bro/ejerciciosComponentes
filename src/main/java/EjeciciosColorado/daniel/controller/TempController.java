package EjeciciosColorado.daniel.controller;
import EjeciciosColorado.daniel.service.TempService;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
@RestController
@RequestMapping("/temperatura")
public class TempController {
    @Autowired
    private TempService service;
    @GetMapping("/convertir")
    public double convertir(@RequestParam double celsius){ return service.cToF(celsius); }
}
