package principal;

import java.util.*;

import modelo.Profesor;
import modelo.Publicacion;
import modelo.Libro;
import modelo.Articulo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Profesor> profes = new ArrayList<>();
        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        int opcion;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1.- Introducir un nuevo profesor");
            System.out.println("2.- Añadir publicación a profesor");
            System.out.println("3.- Libros premiados de un año");
            System.out.println("4.- Listado por departamento");
            System.out.println("5.- Listado de profesores");
            System.out.println("6.- Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); 
            
            switch(opcion) {
                case 1:
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    if(!Profesor.validarEmail(email)) {
                        System.out.println("Email no válido");
                        break;
                    }
                    boolean existe = false;
                    for(Profesor p : profes) {
                        if(p.getEmail().equalsIgnoreCase(email)) {
                            existe = true;
                            break;
                        }
                    }
                    if(existe) {
                        System.out.println("El profesor ya existe");
                        break;
                    }
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Departamento: ");
                    String dept = sc.nextLine();
                    profes.add(new Profesor(email, nombre, dept));
                    System.out.println("Profesor añadido.");
                    break;

                case 2:
                	  System.out.print("Email del profesor: ");
                	    String emailPub = Util.introducirCadena();
                	    
                	    // Buscamos el profesor en la lista
                	    Profesor prof = null;
                	    for(Profesor p : profes) {
                	        if(p.getEmail().equalsIgnoreCase(emailPub)) {
                	            prof = p;
                	            break;
                	        }
                	    }

                	    // Si no se encuentra, mostramos mensaje y salimos del caso
                	    if(prof == null) {
                	        System.out.println("Profesor no encontrado.");
                	        break;
                	    }

                	    // Mostramos información básica del profesor
                	    System.out.println("Profesor: " + prof.getNombre() + " - Departamento: " + prof.getDepartamento());
                	    System.out.println("Publicaciones existentes: " + prof.getNumPublicaciones());

                	    char resp;
                	    do {
                	        // Tipo de publicación
                	        System.out.print("Tipo de publicación (L=Libro / A=Articulo): ");
                	        char tipo = Util.leerChar();

                	        // Fecha y título
                	        System.out.print("Fecha (dd/MM/yyyy): ");
                	        String fecha = Util.introducirCadena();
                	        System.out.print("Título: ");
                	        String titulo = Util.introducirCadena();

                	        if(tipo == 'L' || tipo == 'l') { // Si es libro
                	            System.out.print("ISBN: ");
                	            String isbn = Util.introducirCadena();
                	            System.out.print("Premiado (S/N): ");
                	            boolean premiado = Util.leerChar() == 'S' || Util.leerChar() == 's';
                	            
                	            // Añadimos libro a las publicaciones del profesor
                	            prof.añadirPublicacion(new LibroString(fecha, titulo, isbn, premiado));
                	        } else if(tipo == 'A' || tipo == 'a') { // Si es artículo
                	            System.out.print("Medio: ");
                	            String medio = Util.introducirCadena();
                	            
                	            // Añadimos artículo a las publicaciones del profesor
                	            prof.añadirPublicacion(new ArticuloString(fecha, titulo, medio));
                	        }

                	        // Preguntamos si quiere añadir otra publicación
                	        System.out.print("Añadir otra publicación? (S/N): ");
                	        resp = Util.leerChar();
                	    } while(resp == 'S' || resp == 's'); // Repetimos mientras la respuesta sea S/s
                	    break;
                   

                case 3:
                   

                case 4:
                 

                case 5:
                    

                case 6:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción incorrecta");
            }

        } while(opcion != 6);

        sc.close();
    }
}
