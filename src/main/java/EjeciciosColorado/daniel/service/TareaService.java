package EjeciciosColorado.daniel.service;
import EjeciciosColorado.daniel.model.Tarea;   
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class TareaService {
    private List<Tarea> tareas=new ArrayList<>();
    public Tarea agregar(Tarea t){tareas.add(t); return t;}
    public List<Tarea> listar(){return tareas;}
}
