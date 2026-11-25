
public class HiloCliente extends Thread {

	private Restaurante restaurante;

	public HiloCliente(String nombre, Restaurante restaurante) {
		super(nombre);
		this.restaurante = restaurante;
	}

	@Override
	public void run() {

		// Creamos varios pedidos
		for (int i = 1; i <= 5; i++) {
			Pedido pedido = new Pedido(i, "Plato " + i, 12.5);
			System.out.println("[INFO] Cliente " + getName() + " ha realizado pedido " + pedido);
			restaurante.recibirPedido(pedido);
		}

	}

}
