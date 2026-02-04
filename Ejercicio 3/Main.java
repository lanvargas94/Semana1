public class Main {
    public static void main(String[] args) {
        Usuario u1 = new Usuario("Juan", null, "juan@email.com", null, null, 30, true, false, null);
        Usuario u2 = new Usuario(null, "Perez", "perez@email.com", "555-1111", null, null, false, true, "M");
        Usuario u3 = new Usuario("Ana", "Lopez", null, null, "Calle 123", 25, true, true, null);

        System.out.println(u1);
        System.out.println(u2);
        System.out.println(u3);
    }
}

