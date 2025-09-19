package model;
public class Pelicula {
    public String id;
    public String titulo;
    public String genero;
    public int duracion;

    public Pelicula(String id, String titulo, String genero, String duracion) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = Integer.parseInt(duracion);
    }
    
    @Override
    public String toString() {
        return titulo + " (" + genero + ", " + duracion + " min)";
    }
}