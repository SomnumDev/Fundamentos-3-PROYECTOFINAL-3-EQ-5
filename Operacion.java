
public class Operacion {
    int id;
    String tipo;
    double monto;
    String estado;

    public Operacion(int id, String tipo, double monto) {
        this.id = id;
        this.tipo = tipo;
        this.monto = monto;
        this.estado = "Pendiente";
    }

    public String toString() {
        return "ID " + id + " | " + tipo + " | $" + monto + " | " + estado;
    }
}
