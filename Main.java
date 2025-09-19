import Plan.Plan;
import model.Pelicula;
import model.Usuario;
import model.StreamingPlatform;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StreamingPlatform plataforma = new StreamingPlatform();
        plataforma.cargarPlanes();
        plataforma.cargarPeliculas();

        Scanner scanner = new Scanner(System.in);
        Usuario usuario = null;

        while (true) {
            System.out.println("\n--- Menú Plataforma de Streaming ---");
            System.out.println("1. Registrar un usuario");
            System.out.println("2. Seleccionar un plan y crear una suscripción");
            System.out.println("3. Consultar películas y agregar al historial");
            System.out.println("4. Guardar suscripciones e historiales");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese email: ");
                    String email = scanner.nextLine();
                    usuario = plataforma.registrarUsuario(nombre, email);
                    System.out.println("Usuario " + usuario.getNombre() + " registrado con éxito.");
                    break;
                case 2:
                    if (usuario == null) {
                        System.out.println("Debe registrar un usuario primero.");
                        break;
                    }
                    System.out.println("Planes disponibles:");
                    for (int i = 0; i < plataforma.planes.size(); i++) {
                        Plan plan = plataforma.planes.get(i);
                        System.out.println((i + 1) + ". " + plan.nombre + " ($" + plan.precio + ")");
                    }
                    System.out.print("Seleccione el número de plan: ");
                    int planIdx = Integer.parseInt(scanner.nextLine()) - 1;
                    if (planIdx >= 0 && planIdx < plataforma.planes.size()) {
                        System.out.print("¿Desea crear una suscripción con este plan? (s/n): ");
                        String confirm = scanner.nextLine();
                        if (confirm.equalsIgnoreCase("s")) {
                            usuario.seleccionarPlan(plataforma.planes.get(planIdx));
                        } else {
                            System.out.println("No se creó la suscripción.");
                        }
                    } else {
                        System.out.println("Opción inválida.");
                    }
                    break;
                case 3:
                    if (usuario == null) {
                        System.out.println("Debe registrar un usuario primero.");
                        break;
                    }
                    plataforma.consultarPeliculas();
                    System.out.print("Ingrese el título de la película para agregar al historial: ");
                    String titulo = scanner.nextLine();
                    Pelicula peli = null;
                    for (Pelicula p : plataforma.peliculas) {
                        if (p.titulo.equalsIgnoreCase(titulo)) {
                            peli = p;
                            break;
                        }
                    }
                    if (peli != null) {
                        usuario.agregarAHistorial(peli);
                    } else {
                        System.out.println("Película no encontrada.");
                    }
                    break;
                case 4:
                    plataforma.guardarSuscripciones();
                    plataforma.guardarHistoriales();
                    break;
                case 5:
                    System.out.println("¡Hasta luego!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}