import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class BasicServer {
    public static final int PORT = 6767;
    public static final String FICHERO_LICENCIAS = "licencias_validas.txt";

    public static void start() throws IOException {
        ValidadorLicencias validador = new ValidadorLicencias(FICHERO_LICENCIAS);
        try {
            validador.cargarLicencias();
        } catch (IOException e) {
            System.err.println("Aviso al iniciar: " + e.getMessage());
        }

        ServerSocket serverSocket = null;
        Socket socket = null;

        try {
            serverSocket = new ServerSocket(PORT);
        } catch (IOException e) {
            System.err.println("Error al iniciar el servidor: " + e.getMessage());
            return;
        }

        System.out.println("Servidor iniciado en el puerto " + PORT);
        try {
            socket = serverSocket.accept();
            System.out.println("Conexion aceptada desde " + socket.getInetAddress().getHostAddress());

            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(
                    new BufferedOutputStream(socket.getOutputStream()), true);

            while (true) {
                String lineaCliente = entrada.readLine();
                if (lineaCliente == null) {
                    System.out.println("Cliente desconectado.");
                    break;
                }

                System.out.println("Cliente: " + lineaCliente);

                if (lineaCliente.equals("Adios")) {
                    salida.println("Recibido: Adios");
                    System.out.println("Conexion cerrada por el cliente.");
                    break;
                }

                boolean valida = validador.esValida(lineaCliente);
                if (valida) {
                    salida.println("VALIDA: La licencia de 32 caracteres es correcta.");
                } else {
                    salida.println("NO_VALIDA: La licencia no es valida o no tiene 32 caracteres.");
                }
            }
        } catch (IOException e) {
            System.err.println("Error al aceptar o gestionar la conexión: " + e.getMessage());
        } finally {
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException e) {
                    System.err.println("Error al cerrar el socket: " + e.getMessage());
                }
            }
            if (serverSocket != null) {
                try {
                    serverSocket.close();
                } catch (IOException e) {
                    System.err.println("Error al cerrar el servidor: " + e.getMessage());
                }
            }
        }
    }
}

