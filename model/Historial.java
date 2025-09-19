package model;
import java.util.ArrayList;
import java.util.List;

// Represents the history of movies watched by a user
public class Historial {
    Usuario usuario;
    List<Pelicula> peliculasVistas;

    public Historial(Usuario usuario) {
        this.usuario = usuario;
        this.peliculasVistas = new ArrayList<>();
    }

    public void agregarPelicula(Pelicula pelicula) {
        if (!peliculasVistas.contains(pelicula)) {
            peliculasVistas.add(pelicula);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Historial de " + usuario.nombre + ": ");
        if (peliculasVistas.isEmpty()) {
            sb.append("No se han visto películas.");
        } else {
            for (Pelicula p : peliculasVistas) {
                sb.append(p.titulo).append(", ");
            }
            sb.setLength(sb.length() - 2); // Remove the last comma and space
        }
        return sb.toString();
    }

    public String getPeliculasIds() {
        if (peliculasVistas.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (Pelicula p : peliculasVistas) {
            sb.append(p.id).append(";");
        }
        sb.setLength(sb.length() - 1); // Quitar el último punto y coma
        return sb.toString();
    }

    public String getPeliculasVistasConNombres() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < peliculasVistas.size(); i++) {
            Pelicula p = peliculasVistas.get(i);
            sb.append(p.id).append(":").append(p.titulo);
            if (i < peliculasVistas.size() - 1) sb.append(";");
        }
        return sb.toString();
    }
}