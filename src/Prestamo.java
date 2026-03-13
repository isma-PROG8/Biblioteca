import java.time.LocalDate;

public class Prestamo {
    private Usuario usuario;
    private Libro libro;
    private LocalDate fechaRetiro;
    private LocalDate fechaDevolucion;
    private boolean devuelto;

    public Prestamo(Usuario usuario, Libro libro, LocalDate fechaRetiro) {
        this.usuario = usuario;
        this.libro = libro;
        this.fechaRetiro = fechaRetiro;
        this.fechaDevolucion = fechaRetiro.plusDays(30);
        this.devuelto = false;
    }
    public Usuario getUsuario() {
        return usuario;
    }
    public Libro getLibro() {
        return libro;
    }
    public LocalDate getFechaRetiro() {
        return fechaRetiro;
    }
    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }
    public boolean isDevuelto() {
        return devuelto;
    }
    public void setDevuelto(boolean devuelto) {
        this.devuelto = devuelto;
    }
    @Override
    public String toString() {
        return usuario+ " ha cogido el libro de "+libro+ " en fecha "+fechaRetiro+ " y deberá devolverlo el "+fechaDevolucion;
    }


}