package model;

public class Prestamos {

    private int id;
    private int libro_isbn;
    private int socio_id;
    private String fecha_prestamo;
    private String fecha_devolucion_prevista;
    private String fecha_devolucion_real;
    private String estado;

    public Prestamos(int libro_isbn, int socio_id, String fecha_prestamo, String fecha_devolucion_prevista,
            String fecha_devolucion_real, String estado) {

        this.libro_isbn = libro_isbn;
        this.socio_id = socio_id;
        this.fecha_prestamo = fecha_prestamo;
        this.fecha_devolucion_prevista = fecha_devolucion_prevista;
        this.fecha_devolucion_real = fecha_devolucion_real;
        this.estado = estado;

    }

    public Prestamos(int id, int libro_isbn, int socio_id, String fecha_prestamo, String fecha_devolucion_prevista,
            String fecha_devolucion_real, String estado) {

        this.id = id;
        this.libro_isbn = libro_isbn;
        this.socio_id = socio_id;
        this.fecha_prestamo = fecha_prestamo;
        this.fecha_devolucion_prevista = fecha_devolucion_prevista;
        this.fecha_devolucion_real = fecha_devolucion_real;
        this.estado = estado;

    }

    public String getEstado() {
        return estado;
    }

    public String getFecha_devolucion_prevista() {
        return fecha_devolucion_prevista;
    }

    public String getFecha_devolucion_real() {
        return fecha_devolucion_real;
    }

    public String getFecha_prestamo() {
        return fecha_prestamo;
    }

    public int getId() {
        return id;
    }

    public int getLibro_isbn() {
        return libro_isbn;
    }

    public int getSocio_id() {
        return socio_id;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setFecha_devolucion_prevista(String fecha_devolucion_prevista) {
        this.fecha_devolucion_prevista = fecha_devolucion_prevista;
    }

    public void setFecha_devolucion_real(String fecha_devolucion_real) {
        this.fecha_devolucion_real = fecha_devolucion_real;
    }

    public void setFecha_prestamo(String fecha_prestamo) {
        this.fecha_prestamo = fecha_prestamo;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setLibro_isbn(int libro_isbn) {
        this.libro_isbn = libro_isbn;
    }

    public void setSocio_id(int socio_id) {
        this.socio_id = socio_id;
    }

}
