package model;
import Plan.Plan;
import Plan.PlanBasico;
import Plan.PlanPremium;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class StreamingPlatform {
    public List<Usuario> usuarios;
    public List<Plan> planes;
    public List<Pelicula> peliculas;

    public StreamingPlatform() {
        this.usuarios = new ArrayList<>();
        this.planes = new ArrayList<>();
        this.peliculas = new ArrayList<>();
    }

    public Usuario registrarUsuario(String nombre, String email) {
        String id = String.valueOf(usuarios.size() + 1);
        Usuario usuario = new Usuario(id, nombre, email);
        usuarios.add(usuario);
        return usuario;
    }

    public void cargarPlanes() {
        try (BufferedReader br = new BufferedReader(new FileReader("planes.txt"))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] datos = line.split(",");
                if (datos.length < 5) continue; // Salta líneas incompletas
                if (datos[0].equals("Basico")) {
                    planes.add(new PlanBasico(datos[1], datos[2], datos[3], Integer.parseInt(datos[4])));
                } else if (datos[0].equals("Premium") && datos.length >= 6) {
                    planes.add(new PlanPremium(datos[1], datos[2], datos[3], datos[4], datos[5]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar los planes: " + e.getMessage());
        }
    }

    public void cargarPeliculas() {
        try (BufferedReader br = new BufferedReader(new FileReader("peliculas.txt"))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] datos = line.split(",");
                if (datos.length < 4) continue; // Salta líneas incompletas
                peliculas.add(new Pelicula(datos[0], datos[1], datos[2], datos[3]));
            }
        } catch (IOException e) {
            System.out.println("Error al cargar las peliculas: " + e.getMessage());
        }
    }

    public void consultarPeliculas() {
        System.out.println("\nPelículas Disponibles:");
        for (Pelicula pelicula : peliculas) {
            System.out.println(pelicula.titulo);
        }
    }

    public void guardarSuscripciones() {
        try (FileWriter fw = new FileWriter("suscripciones.txt")) {
            fw.write("id,usuario,plan,fechaInicio,fechaVencimiento\n");
            for (Usuario usuario : usuarios) {
                for (Suscripcion suscripcion : usuario.suscripciones) {
                    fw.write(suscripcion.usuario.id + "," + suscripcion.usuario.nombre + "," + suscripcion.plan.nombre + "," + suscripcion.fechaInicio + "," + suscripcion.fechaVencimiento + "\n");
                }
            }
            System.out.println("Suscripciones guardadas en suscripciones.txt");
        } catch (IOException e) {
            System.out.println("Error al guardar suscripciones: " + e.getMessage());
        }
    }

    public void guardarHistoriales() {
        try (FileWriter fw = new FileWriter("historiales.txt")) {
            fw.write("usuario,peliculasVistas\n");
            for (Usuario usuario : usuarios) {
                fw.write(usuario.nombre + "," + usuario.historial.getPeliculasVistasConNombres() + "\n");
            }
            System.out.println("Historiales guardados en historiales.txt");
        } catch (IOException e) {
            System.out.println("Error al guardar historiales: " + e.getMessage());
        }
    }
}