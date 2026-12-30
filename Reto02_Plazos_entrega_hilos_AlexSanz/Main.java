public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente();

        //Generamos el hilo del cliente

        Thread clienteHilo = new Thread(cliente, "Cliente");

        System.out.println("Estado antes de iniciar: " + clienteHilo.getState());
        clienteHilo.start();

        try {
            clienteHilo.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }

        System.out.println("Estado despues de terminar: " + clienteHilo.getState());
    }
}