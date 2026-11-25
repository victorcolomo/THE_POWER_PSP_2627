public class Principal {

    public static void main(String[] args) {

        // Creamos la variable compartida
        Restaurante restaurante = new Restaurante();

        // Creamos los cocineros
        HiloCocinero cocinero1 = new HiloCocinero("Pepe", restaurante);
        HiloCocinero cocinero2 = new HiloCocinero("Juan", restaurante);

        // Creamos los clientes
        HiloCliente cliente1 = new HiloCliente("Andres", restaurante);
        HiloCliente cliente2 = new HiloCliente("Ana", restaurante);

        // Iniciamos los clientes
        cliente1.start();
        cliente2.start();

        try {
            // Esperamos a que terminen los clientes
            cliente1.join();
            cliente2.join();

            // Indicamos a los cocineros que ya no hay más pedidos
            restaurante.cerrarRestaurante();
            System.out.println("=== CERRADO EL RESTAURANTE ===");

            // Esperamos a que terminen los cocineros
            cocinero1.esperarFin();
            cocinero2.esperarFin();
            
            // Cerramos el ExecutorService
            restaurante.cerrarExecutor();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}