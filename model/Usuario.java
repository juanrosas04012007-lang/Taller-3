package model;
import java.util.ArrayList;
import java.util.List;
import Plan.Plan;

// Manages Users and their relationships
public class Usuario {
    String id;
    String nombre;
    String email;
    List<Suscripcion> suscripciones;
    Historial historial;

    public Usuario(String id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.suscripciones = new ArrayList<>();
        this.historial = new Historial(this);
    }

    public void seleccionarPlan(Plan plan) {
        Suscripcion nuevaSuscripcion = new Suscripcion(this, plan);
        suscripciones.add(nuevaSuscripcion);
        System.out.println(nombre + " se ha suscrito al plan " + plan.nombre + ".");
    }

    public void agregarAHistorial(Pelicula pelicula) {
        historial.agregarPelicula(pelicula);
        System.out.println(pelicula.titulo + " se ha agregado al historial de " + nombre + ".");
    }

    public String getNombre() {
        return nombre;
    }
}
