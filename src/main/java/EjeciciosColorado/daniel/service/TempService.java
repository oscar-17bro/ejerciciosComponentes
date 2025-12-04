package EjeciciosColorado.daniel.service;

import org.springframework.stereotype.Service;
@Service
public class TempService {
    public double cToF(double c){ return (c*9/5)+32; }
}
