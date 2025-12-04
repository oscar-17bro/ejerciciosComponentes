package EjeciciosColorado.daniel.service;
import org.springframework.stereotype.Service;
@Service
public class EdadService {
    public String validar(String nombre,int edad){
        return edad>=18? nombre+" es mayor de edad xd": nombre+" es menor de edad pobrecito";
    }
}
