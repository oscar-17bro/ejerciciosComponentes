package EjeciciosColorado.daniel.service;
import EjeciciosColorado.daniel.model.Libro;   
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class LibroService {
    private List<Libro> libros=new ArrayList<>();
    public Libro agregar(Libro l){libros.add(l); return l;}
    public List<Libro> buscarPorAutor(String autor){
        return libros.stream().filter(l->l.getAutor().equalsIgnoreCase(autor)).toList();
    }
}
