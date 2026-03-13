import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Usuario> usuarios=new ArrayList<Usuario>();
    private List<Libro> libros =new ArrayList<Libro>();
    private List<Prestamo>prestamos = new ArrayList<Prestamo>();



    public List<Libro> getLibros() {
        return libros;
    }
    public void setLibros(List<Libro> libros) {
        this.libros = libros;
    }
    public List<Prestamo> getPrestamos() {
        return prestamos;
    }
    public void setPrestamos(List<Prestamo> prestamos) {
        this.prestamos = prestamos;
    }
    public List<Usuario> getUsuarios() {
        return usuarios;
    }
    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }
    public void addLibro(Libro libro) {
        libros.add(libro);
    }
    public void addUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }
    public boolean hacerPrestamo(Prestamo prestamo) {
        if (prestamo.getLibro().getStock()<=0) {
           return false;
        }
        prestamo.getLibro().setStock(prestamo.getLibro().getStock()-1);
            prestamos.add(prestamo);
            return true;
    }
    public boolean hacerDevolucion (Prestamo prestamo){
        prestamo.setDevuelto(true);
        int stockActual=prestamo.getLibro().getStock();
        prestamo.getLibro().setStock(stockActual + 1);
        return true;


    }

}
