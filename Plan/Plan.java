package Plan;
public class Plan {
    public String id;
    public String nombre;
    public double precio;

    public Plan(String id, String nombre, String precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = Double.parseDouble(precio);
    }
}
