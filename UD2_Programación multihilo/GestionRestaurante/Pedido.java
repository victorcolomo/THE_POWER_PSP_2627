public class Pedido {

    private int id;
    private String nombrePlato;
    private double precio;
    private boolean preparando;

    public Pedido(int id, String nombrePlato, double precio) {
        this.id = id;
        this.nombrePlato = nombrePlato;
        this.precio = precio;
        this.preparando = false;
    }

    // Impedimos que dos cocineros preparen el mismo pedido
    public synchronized boolean comenzarPreparacion() {

        if (preparando) {
            return false;
        } else {
            preparando = true;
            return true;
        }
    }

    @Override
    public String toString() {
        return "id=" + id + ", nombrePlato=" + nombrePlato + ", precio=" + precio + ", preparando=" + (preparando ? "Sí" : "No");
    }
}