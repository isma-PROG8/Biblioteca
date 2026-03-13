import java.time.LocalDate;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
       Scanner sc=new Scanner(System.in);
       int opcion=0;

       do {
           System.out.println("=== BIBLIOTECA ===\n" +
               "1. Registrar usuario\n" +
               "2. Registrar libro\n" +
               "3. Ver libros disponibles\n" +
               "4. Hacer préstamo\n" +
               "5. Devolver libro\n" +
               "6. Salir\n" +
               "Elige una opción:");
          opcion =sc.nextInt();
          sc.nextLine();
          switch (opcion) {
              case 1:

                  System.out.println("Ingresa tu nombre : ");
                 String nombre=sc.nextLine();
                  System.out.println("Ingresa tu telefono : ");
                 String telefono=sc.nextLine();
                  System.out.println("Ingresa tu email: ");
                 String email=sc.nextLine();
                 Usuario usuario=new Usuario(nombre, telefono, email);
                 biblioteca.addUsuario(usuario);
                 System.out.println("Usuario registrado exitosamente");
                 break;

              case 2:

                  System.out.println("Registra un libro ,titulo : ");
                  String titulo=sc.nextLine();
                  System.out.println("Registra un libro ,autor : ");
                  String autor=sc.nextLine();
                  System.out.println("Registra un libro ,numero de paginas : ");
                  int numPaginas=sc.nextInt();
                  System.out.println("Registra un libro ,cantidad de libros que ingresas : ");
                  int stock=sc.nextInt();
                  Libro libro=new Libro(titulo, autor, numPaginas, stock);
                  biblioteca.addLibro(libro);
                  System.out.println("Libro registrado exitosamente");
                  break;
              case 3:

                  System.out.println("Aqui tienes todos los libros disponibles");
                  biblioteca.getLibros().forEach(System.out::println);
                  break;
              case 4:
                  System.out.println("LISTA DE USUARIOS Y LIBROS");
                  biblioteca.getUsuarios().forEach(System.out::println);
                  biblioteca.getLibros().forEach(System.out::println);
                  System.out.println("Dime el id de Usuario que hace el prestamo : ");
                  int idUsuario=sc.nextInt();
                  System.out.println("Dime el id del libro que te quieres llevar : ");
                  int idLibro=sc.nextInt();
                  Usuario usuarioEncontrado=null;
                  for(Usuario u:biblioteca.getUsuarios()){
                      if(u.getId()==idUsuario){
                          usuarioEncontrado=u;
                      }
                  }
                  Libro libroEncontrado=null;
                  for(Libro l:biblioteca.getLibros()){
                      if(l.getId()==idLibro){
                          libroEncontrado=l;
                      }
                  }
                  if(usuarioEncontrado == null || libroEncontrado == null) {
                      System.out.println("Usuario o libro no encontrado");
                  }
                  else {

                      Prestamo prestamo = new Prestamo(usuarioEncontrado, libroEncontrado, LocalDate.now());
                      boolean resultado = biblioteca.hacerPrestamo(prestamo);
                      if (resultado == true) {
                          System.out.println("Prestamo registrado exitosamente");
                      } else {
                          System.out.println("Prestamo no registrado exitosamente");

                      }
                  }
                  break;

                  case 5:

                      for(Prestamo p:biblioteca.getPrestamos()) {
                          if (!p.isDevuelto()) {
                              System.out.println(p);
                          }
                      }

                      System.out.println("que libro quieres devolver, dime su id: ");
                      int idlib=sc.nextInt();

                      for (Prestamo p:biblioteca.getPrestamos()){
                      if(p.getLibro().getId()==idlib&&!p.isDevuelto()){
                          biblioteca.hacerDevolucion(p);
                      System.out.println("Libro devuelto exitosamente");}
                      }
                      break;
                      case 6:

                          System.out.println("HASTA LUEGO");
                          break;
          }










       } while (opcion !=6);
       sc.close();









    }
}