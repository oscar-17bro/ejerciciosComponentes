package EjeciciosColorado.daniel.model;
public class Producto {
    private String nombre;
    private double precio;
    private String categoria;

    public Producto(){}
    public Producto(String n,double p,String c){
        this.nombre=n; this.precio=p; this.categoria=c;
    }
    public String getNombre(){return nombre;}
    public void setNombre(String n){this.nombre=n;}
    public double getPrecio(){return precio;}
    public void setPrecio(double p){this.precio=p;}
    public String getCategoria(){return categoria;}
    public void setCategoria(String c){this.categoria=c;}
}
