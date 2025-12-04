package EjeciciosColorado.daniel.service;
import org.springframework.stereotype.Service;
@Service
public class CalcService {
    public double suma(double a,double b){return a+b;}
    public double resta(double a,double b){return a-b;}
    public double mult(double a,double b){return a*b;}
    public double div(double a,double b){return a/b;}
}
