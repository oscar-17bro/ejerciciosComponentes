package EjeciciosColorado.daniel.service;
import org.springframework.stereotype.Service;
@Service

public class SaludoService {
    public String saludar(String nombre){ return "y entonces como es "+nombre+"!"; }
}
