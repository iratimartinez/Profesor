package modelo;

import java.util.ArrayList;

public class Profesor {
    private String email;
    private String nombre;
    private String departamento;
    private ArrayList<Publicacion> publicaciones;

    public Profesor(String email, String nombre, String departamento) {
        this.email = email;
        this.nombre = nombre;
        this.departamento = departamento;
        this.publicaciones = new ArrayList<>();
    }

    public String getEmail() {
        return email;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public ArrayList<Publicacion> getPublicaciones() {
        return publicaciones;
    }

    public void añadirPublicacion(Publicacion p) {
        publicaciones.add(p);
    }

    public int getNumPublicaciones() {
        return publicaciones.size();
    }

    // Método de validación de email
    public static boolean validarEmail(String email) {
        if (email == null) return false;
        String regex = "^[a-zA-Z0-9._]+@[a-zA-Z]+\\.[a-zA-Z]+$";
        return email.matches(regex);
    }
}
