package EjeciciosColorado.daniel.model;
public class Tarea {
    private String titulo;
    private String descripcion;
    private String estado;
    public Tarea(){}
    public Tarea(String t,String d,String e){
        this.titulo=t; this.descripcion=d; this.estado=e;
    }
    public String getTitulo(){return titulo;}
    public void setTitulo(String t){this.titulo=t;}
    public String getDescripcion(){return descripcion;}
    public void setDescripcion(String d){this.descripcion=d;}
    public String getEstado(){return estado;}
    public void setEstado(String e){this.estado=e;}
}
