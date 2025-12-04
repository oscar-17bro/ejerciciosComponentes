package EjeciciosColorado.daniel.model;
public class Libro {
    
    
    private String titulo;
    private String autor;
    private int anio;
    public Libro(){}
    public Libro(String t,String a,int an){
        this.titulo=t; this.autor=a; this.anio=an;
    }
    public String getTitulo(){return titulo;}
    public void setTitulo(String t){this.titulo=t;}
    public String getAutor(){return autor;}
    public void setAutor(String a){this.autor=a;}
    public int getAnio(){return anio;}
    public void setAnio(int a){this.anio=a;}
}
