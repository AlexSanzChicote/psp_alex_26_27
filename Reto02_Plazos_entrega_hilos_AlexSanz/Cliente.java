public class Cliente implements Runnable {

    @Override
    public void run() {

        //Grupo comun para los hilos de vendedores

        ThreadGroup grupoVendedores = new ThreadGroup("Vendedores");

        Vendedor vendedor1 = new Vendedor("Vendedor 1");
        Vendedor vendedor2 = new Vendedor("Vendedor 2");
        Vendedor vendedor3 = new Vendedor("Vendedor 3");

        //Generamos los hilos

        Thread hilo1 = new Thread(grupoVendedores, vendedor1, "Vendedor 1");
        Thread hilo2 = new Thread(grupoVendedores, vendedor2, "Vendedor 2");
        Thread hilo3 = new Thread(grupoVendedores, vendedor3, "Vendedor 3");

        //Iniciamos todos en paralelo antes de esperar

        hilo1.start();
        hilo2.start();
        hilo3.start();

        try {
            hilo1.join();
            hilo2.join();
            hilo3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
            return;
        }

        //Comparamos ofertas (en empate se queda el primero)

        Vendedor[] vendedores = { vendedor1, vendedor2, vendedor3 };
        Vendedor mejorVendedor = null;

        for (int i = 0; i < vendedores.length; i++) {
            Vendedor actual = vendedores[i];
            if (actual.getDiasEntrega() != -1) {
                if (mejorVendedor == null || actual.getDiasEntrega() < mejorVendedor.getDiasEntrega()) {
                    mejorVendedor = actual;
                }
            }
        }

        if (mejorVendedor != null) {
            System.out.println("Cliente elige a " + mejorVendedor.getNombre()
                    + " con " + mejorVendedor.getDiasEntrega() + " dias.");
        }
    }
}