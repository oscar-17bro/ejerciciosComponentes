package EjeciciosColorado.daniel.controller;
import EjeciciosColorado.daniel.service.UserService;
import EjeciciosColorado.daniel.model.User;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
@RestController
@RequestMapping("/usuarios")
public class UserController {
    @Autowired
    private UserService service;

    @PostMapping("/registrar")
    public User registrar(@RequestBody User u){ return service.registrar(u); }

    @GetMapping("/listar")
    public List<User> listar(){ return service.listar(); }

    @DeleteMapping("/eliminar")
    public String eliminar(@RequestParam String correo){ service.eliminar(correo); return "Eliminado"; }
}
