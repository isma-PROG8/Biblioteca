public class Libro {
    private String titulo;
    private String autor;
    private int numPaginas;
    private int stock;
    private int id;
    static int contadorId = 0;


    public Libro(String titulo, String autor, int numPaginas, int stock){
        this.titulo = titulo;
        this.autor = autor;
        this.numPaginas = numPaginas;
        this.stock = stock;
        this.id = ++contadorId;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public int getNumPaginas() {
        return numPaginas;
    }
    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public int getId() {
        return id;
    }



    @Override
    public String toString() {
      return  "El libro " + titulo + " del autor " + autor + "con id "+id+ "  tiene " + numPaginas + " y nos quedan " + stock + " disponibles ";

    }
}
