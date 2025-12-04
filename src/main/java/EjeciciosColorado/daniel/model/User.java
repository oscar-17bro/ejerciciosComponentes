package EjeciciosColorado.daniel.model;
public class User {
    private String nombre;
    private String correo;
    private int edad;

    public User(){}
    public User(String nombre, String correo, int edad){
        this.nombre=nombre;
        this.correo=correo;
        this.edad=edad;
    }
    public String getNombre(){return nombre;}
    public void setNombre(String n){this.nombre=n;}
    public String getCorreo(){return correo;}
    public void setCorreo(String c){this.correo=c;}
    public int getEdad(){return edad;}
    public void setEdad(int e){this.edad=e;}
}
