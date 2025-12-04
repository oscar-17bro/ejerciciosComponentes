package EjeciciosColorado.daniel.service;
import org.springframework.stereotype.Service;
@Service
public class MonedaService {
    private final double tasa=4200;
    public double convertir(double usd){return usd*tasa;}
}
