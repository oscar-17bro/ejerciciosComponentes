package EjeciciosColorado.daniel.controller;
import EjeciciosColorado.daniel.service.CalcService;


import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
@RestController
@RequestMapping("/calc")
public class CalcController {
    @Autowired
    private CalcService service;

    @GetMapping("/sumar")
    public double sumar(@RequestParam double a,@RequestParam double b){return service.suma(a,b);}
    @GetMapping("/restar")
    public double restar(@RequestParam double a,@RequestParam double b){return service.resta(a,b);}
    @GetMapping("/multiplicar")
    public double mult(@RequestParam double a,@RequestParam double b){return service.mult(a,b);}
    @GetMapping("/dividir")
    public double div(@RequestParam double a,@RequestParam double b){return service.div(a,b);}
}
