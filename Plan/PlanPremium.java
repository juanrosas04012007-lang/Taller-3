package Plan;
public class PlanPremium extends Plan {
    public int numPantallas;
    public String calidadVideo;

    public PlanPremium(String id, String nombre, String precio, String numPantallas, String calidadVideo) {
        super(id, nombre, precio);
        this.numPantallas = Integer.parseInt(numPantallas);
        this.calidadVideo = calidadVideo;
    }
}
