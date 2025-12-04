package EjeciciosColorado.daniel.controller;
import EjeciciosColorado.daniel.service.MotivacionService;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
@RestController
@RequestMapping("/motivacion")
public class MotivacionController {
    @Autowired
    private MotivacionService service;
    @GetMapping
    public String mensaje(){return service.getMensaje();}
}
