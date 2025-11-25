package model;

public class Autores {

    private int id;
    private String nombre;
    private String nacionalidad;

    public Autores(String nombre, String nacionalidad ){
    
        this.nombre= nombre;
        this.nacionalidad=nacionalidad;
      
    }

    public Autores(int id,String nombre, String nacionalidad ){
        this.id= id;
        this.nombre= nombre;
        this.nacionalidad=nacionalidad;
      
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
    
    public String getNacionalidad() {
        return nacionalidad;
    }
}
