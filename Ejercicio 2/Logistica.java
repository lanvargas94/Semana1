public class Logistica {
    public void planearEntrega(String tipoTransporte) {
        if (tipoTransporte != null) {
            if ("camion".equals(tipoTransporte)) {
                Camion camion = new Camion();
                camion.entrega();
            } else {
                if ("barco".equals(tipoTransporte)) {
                    Barco barco = new Barco();
                    barco.entrega();
                } else {
                    if ("bicicleta".equals(tipoTransporte)) {
                        Bicicleta bicicleta = new Bicicleta();
                        bicicleta.entrega();
                    } else {
                        System.out.println("Tipo no soportado: " + tipoTransporte);
                    }
                }
            }
        } else {
            System.out.println("Tipo no soportado: null");
        }
    }

    public static void main(String[] args) {
        Logistica logistica = new Logistica();
        logistica.planearEntrega("camion");
        logistica.planearEntrega("barco");
        logistica.planearEntrega("bicicleta");
        logistica.planearEntrega("avion");
    }
}

class Camion {
    public void entrega() {
        System.out.println("Entrega en camion");
    }
}

class Barco {
    public void entrega() {
        System.out.println("Entrega en barco");
    }
}

class Bicicleta {
    public void entrega() {
        System.out.println("Entrega en bicicleta");
    }
}
