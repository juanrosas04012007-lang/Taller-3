package model;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import Plan.Plan;

public class Suscripcion {
    Usuario usuario;
    Plan plan;
    LocalDateTime fechaInicio;
    LocalDateTime fechaVencimiento;

    public Suscripcion(Usuario usuario, Plan plan) {
        this.usuario = usuario;
        this.plan = plan;
        this.fechaInicio = LocalDateTime.now();
        this.fechaVencimiento = fechaInicio.plusDays(30);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return "Suscripción de " + usuario.nombre + " al plan " + plan.nombre + ". Activa desde: " + fechaInicio.format(formatter) + " hasta: " + fechaVencimiento.format(formatter);
    }
}