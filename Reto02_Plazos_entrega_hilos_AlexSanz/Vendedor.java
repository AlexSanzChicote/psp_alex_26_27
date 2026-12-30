import java.util.Random;

public class Vendedor implements Runnable {

    //Propiedades

    String nombre;
    int diasEntrega;

    public Vendedor(String nombre) {
        this.nombre = nombre;
        this.diasEntrega = -1;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(500);
            Random random = new Random();
            diasEntrega = random.nextInt(7) + 1; // Entre 1 y 7 incluidos
            System.out.println(nombre + " ofrece un plazo de " + diasEntrega + " dias.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
    }

    //Getters y Setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDiasEntrega() {
        return diasEntrega;
    }

    public void setDiasEntrega(int diasEntrega) {
        this.diasEntrega = diasEntrega;
    }
}