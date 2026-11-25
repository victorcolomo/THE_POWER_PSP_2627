import java.util.concurrent.Callable;
import java.util.concurrent.Future;

public class HiloCocinero implements Runnable {

    private Restaurante restaurante;
    private Thread hilo;

    public HiloCocinero(String nombre, Restaurante restaurante) {
        this.hilo = new Thread(this, nombre);
        this.restaurante = restaurante;
        this.hilo.start();
    }

    @Override
    public void run() {

        try {

            // Bucle mientras el restaurante esté abierto
            while (restaurante.isAbierto()) {

                // Recoger un pedido
                Pedido pedido = restaurante.obtenerPedido();

                if (pedido != null) {
                    // Indicamos que el pedido comienza a prepararse
                    pedido.comenzarPreparacion();

                    System.out.println("[INFO] Cocinero " + hilo.getName()+ " recoge pedido " + pedido);

                    // Creamos una tarea Callable
                    Callable<Pedido> tarea = () -> {
                        // Simulamos la preparación del pedido
                        Thread.sleep(1000);
                        System.out.println("[INFO] Cocinero " + hilo.getName()+ " ha preparado el pedido " + pedido);
                        return pedido;
                    };

                    // Enviamos la tarea al ExecutorService
                    Future<Pedido> resultado = restaurante.enviarTarea(tarea);

                    // Esperamos a que termine la preparación
                    Pedido pedidoPreparado = resultado.get();

                    // Marcamos el pedido como completado
                    restaurante.completarPedido(pedidoPreparado);
                }
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void esperarFin() throws InterruptedException {
        hilo.join();
    }
}