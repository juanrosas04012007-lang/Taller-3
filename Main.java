import Plan.Plan;
import model.Pelicula;
import model.Usuario;
import model.StreamingPlatform;

public class Main {
    public static void main(String[] args) {
        StreamingPlatform plataforma = new StreamingPlatform();
        plataforma.cargarPlanes();
        plataforma.cargarPeliculas();

        Usuario usuario1 = plataforma.registrarUsuario("Ana Pérez", "ana.perez@email.com");

        // Buscar el plan básico por nombre
        Plan planBasico = null;
        for (Plan p : plataforma.planes) {
            if (p.nombre.equalsIgnoreCase("Basico")) {
                planBasico = p;
                break;
            }
        }
        if (planBasico != null) {
            usuario1.seleccionarPlan(planBasico);
        } else {
            System.out.println("Basic plan not found. Check 'planes.txt'.");
        }

        plataforma.consultarPeliculas();

        // Buscar películas por título
        Pelicula peliculaInception = null;
        Pelicula peliculaMatrix = null;
        for (Pelicula p : plataforma.peliculas) {
            if (p.titulo.equalsIgnoreCase("Origen")) {
                peliculaInception = p;
            }
            if (p.titulo.equalsIgnoreCase("Matrix")) {
                peliculaMatrix = p;
            }
        }
        if (peliculaInception != null) {
            usuario1.agregarAHistorial(peliculaInception);
        }
        if (peliculaMatrix != null) {
            usuario1.agregarAHistorial(peliculaMatrix);
        }

        plataforma.guardarSuscripciones();
        plataforma.guardarHistoriales();
    }
}