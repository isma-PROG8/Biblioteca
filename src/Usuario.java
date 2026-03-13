import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nombre;
    private String telefono;
    private String email;
    private int id;
    private static int sumaId = 0;
   private List<Libro> libros=new ArrayList<Libro>();



    public Usuario(String nombre, String telefono, String email) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.id = ++sumaId;
    }
    public String getNombre() {
        return nombre;

    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public int getId() {
        return id;
    }
    @Override
    public String toString() {
        return "Nombre "+nombre+" ,con id " +id+ " ,telefono "+telefono+" y correo "+email ;
    }
}
