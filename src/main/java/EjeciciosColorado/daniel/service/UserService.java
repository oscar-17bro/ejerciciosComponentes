package EjeciciosColorado.daniel.service;
import EjeciciosColorado.daniel.model.User;   
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class UserService {
    private List<User> users = new ArrayList<>();
    public User registrar(User u){ users.add(u); return u; }
    public List<User> listar(){ return users; }
    public void eliminar(String correo){ users.removeIf(u->u.getCorreo().equals(correo)); }
}
