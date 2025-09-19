package Plan;
public class PlanBasico extends Plan {
    public int numPantallas;
 

  public PlanBasico(String id, String nombre, String precio, int numPantallas) {
        super(id, nombre,precio);
        this.numPantallas = numPantallas;
    }
}
