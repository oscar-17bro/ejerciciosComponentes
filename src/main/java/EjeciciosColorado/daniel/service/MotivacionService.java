package EjeciciosColorado.daniel.service;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class MotivacionService {
    private List<String> mensajes=List.of(
        "eres muy pro",
        "Sigue adelante",
        "Tú puedes  con todo yo no ",
        "Hoy es un gran día para pola"
    );
    public String getMensaje(){
        return mensajes.get(new Random().nextInt(mensajes.size()));
    }
}
