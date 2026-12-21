import java.io.IOException;

public  class Main{
    public static  void main (String[] args) {

        try {
            BasicCliente.start();
        } catch (IOException e) {
            System.err.println("Error al iniciar el cliente: " + e.getMessage());
        }

        try {
            BasicServer.start();
        } catch (IOException e) {
            System.err.println("Error al iniciar el Servidor: " + e.getMessage());
        }

        ValidadorLicencias validador = new ValidadorLicencias("licencias_validas.txt");
        try {
            validador.cargarLicencias();
            System.out.println("Valida: " + validador.esValida("A1B2C3D4E5F6G7H8I9J0K1L2M3N4O5P6"));
            System.out.println("Corta:  " + validador.esValida("1234"));
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

}


