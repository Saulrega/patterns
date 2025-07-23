package patterns.behavioral.visitor;

public class Servicio implements ElementoFactura {
    public String descripcion;
    public int horas;
    public double tarifa;

    public Servicio(String descripcion, int horas, double tarifa) {
        this.descripcion = descripcion;
        this.horas = horas;
        this.tarifa = tarifa;
    }

    @Override
    public void aceptar(Visitante visitante) {
        visitante.visitar(this);
    }
}

