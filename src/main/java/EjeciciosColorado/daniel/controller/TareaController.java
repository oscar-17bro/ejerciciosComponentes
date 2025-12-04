package EjeciciosColorado.daniel.controller;
import EjeciciosColorado.daniel.service.TareaService;
import EjeciciosColorado.daniel.model.Tarea;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
@RestController
@RequestMapping("/tareas")
public class TareaController {
    @Autowired
    private TareaService service;
    @PostMapping("/agregar")
    public Tarea agregar(@RequestBody Tarea t){return service.agregar(t);}
    @GetMapping("/listar")
    public List<Tarea> listar(){return service.listar();}
}
