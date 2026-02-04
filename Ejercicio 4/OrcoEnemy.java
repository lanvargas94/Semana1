public class OrcoEnemy {
    public OrcoEnemy() {
        System.out.println("Cargando modelo 3D del Orco...");
        System.out.println("Cargando texturas...");
        System.out.println("Cargando IA...");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            new OrcoEnemy();
        }
    }
}
