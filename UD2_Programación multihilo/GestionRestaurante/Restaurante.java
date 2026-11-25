import java.util.ArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Restaurante {

    // Cola para almacenar los pedidos
    private BlockingQueue<Pedido> colaPedidos = new LinkedBlockingQueue<Pedido>();

    // Control de pedidos completados
    private AtomicInteger contadorPedidosCompletados = new AtomicInteger(0);

    // Indica si el restaurante está abierto
    private volatile boolean abierto = true;

    // Lista de pedidos completados
    private ArrayList<Pedido> pedidosCompletados = new ArrayList<Pedido>();

    // Grupo de dos hilos para ejecutar las tareas
    private ExecutorService executor = Executors.newFixedThreadPool(2);

    // Método usado por los clientes
    public void recibirPedido(Pedido pedido) {
        if (abierto) {
            colaPedidos.add(pedido);
            System.out.println("[INFO] Nuevo pedido: " + pedido);
        }
    }

    // Método usado por los cocineros
    public Pedido obtenerPedido() throws InterruptedException {
        return colaPedidos.take();
    }

    // Envía una tarea Callable al ExecutorService
    public Future<Pedido> enviarTarea(Callable<Pedido> tarea) {
        return executor.submit(tarea);
    }

    // Método usado por los cocineros
    public void completarPedido(Pedido pedido) {
        contadorPedidosCompletados.incrementAndGet();
        synchronized (pedidosCompletados) {
            pedidosCompletados.add(pedido);
        }
        System.out.println("[INFO] Pedido completo: " + pedido);
    }

    public void cerrarRestaurante() {
        abierto = false;
    }

    public boolean isAbierto() {
        return abierto;
    }
    
    public void cerrarExecutor() {
        executor.shutdown();
    }
}