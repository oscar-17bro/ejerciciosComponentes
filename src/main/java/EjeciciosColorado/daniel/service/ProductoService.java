package EjeciciosColorado.daniel.service;
import EjeciciosColorado.daniel.model.Producto;   
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class ProductoService {
    private List<Producto> productos=new ArrayList<>();
    public Producto agregar(Producto p){productos.add(p); return p;}
    public List<Producto> listar(){return productos;}
    public List<Producto> buscarPorCategoria(String cat){
        return productos.stream().filter(p->p.getCategoria().equalsIgnoreCase(cat)).toList();
    }
}
