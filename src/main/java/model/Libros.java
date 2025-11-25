package model;

public class Libros {
    private int isbn;
    private String titulo;
    private int autor_id;
    private int año_publicacion;
    private int cantidad_total;
    private int cantidad_disponible;


    public Libros(String titulo, int autor_id, int año_publicacion, int cantidad_total, int cantidad_disponible) {
        this.titulo = titulo;
        this.autor_id = autor_id;
        this.año_publicacion = año_publicacion;
        this.cantidad_total = cantidad_total;
        this.cantidad_disponible = cantidad_disponible;

    }

    public Libros(int isbn, String titulo, int autor_id, int año_publicacion, int cantidad_total,
            int cantidad_disponible) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor_id = autor_id;
        this.año_publicacion = año_publicacion;
        this.cantidad_total = cantidad_total;
        this.cantidad_disponible = cantidad_disponible;

    }

    public int getAutor_id() {
        return autor_id;
    }

    public int getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAño_publicacion() {
        return año_publicacion;
    }

    public int getCantidad_disponible() {
        return cantidad_disponible;
    }

    public int getCantidad_total() {
        return cantidad_total;
    }

    public void setAutor_id(int autor_id) {
        this.autor_id = autor_id;
    }

    public void setAño_publicacion(int año_publicacion) {
        this.año_publicacion = año_publicacion;
    }

    public void setCantidad_disponible(int cantidad_disponible) {
        this.cantidad_disponible = cantidad_disponible;
    }

    public void setCantidad_total(int cantidad_total) {
        this.cantidad_total = cantidad_total;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

}
