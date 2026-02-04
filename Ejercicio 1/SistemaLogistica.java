import java.util.Random;

class DatabaseConnection {
    private static final Random RANDOM = new Random();

    public DatabaseConnection() {
        System.out.println("Abriendo conexión a PostgreSQL en puerto 5432...");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        int numero = RANDOM.nextInt(1000) + 1;
        System.out.println("¡Conexión #" + numero + " establecida con éxito!");
    }

    public void guardarPedido(String pedido) {
        System.out.println("Guardando " + pedido + "...");
    }
}

public class SistemaLogistica {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            String pedido = "Pedido de Cliente #" + i;
            DatabaseConnection conexion = new DatabaseConnection();
            conexion.guardarPedido(pedido);
        }
    }
}

