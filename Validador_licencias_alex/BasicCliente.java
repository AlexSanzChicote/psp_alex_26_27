import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class BasicCliente {

    public static void start() throws IOException {
        Socket socketCliente = null;
        BufferedReader entrada = null;
        PrintWriter salida = null;

        try {
            socketCliente = new Socket("localhost", 6767);
            entrada = new BufferedReader(
                    new InputStreamReader(socketCliente.getInputStream()));
            salida = new PrintWriter(socketCliente.getOutputStream(), true);
        } catch (IOException e) {
            System.err.println("Error al conectar con el servidor: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        Scanner stdIn = new Scanner(System.in);
        String lineaUsuario, lineaServidor;

        System.out.println("Conectado al servidor. Pega una licencia de 32 caracteres (o escribe 'Adios' para salir):");

        try {
            while (true) {
                System.out.print("> ");
                lineaUsuario = stdIn.nextLine().trim();

                if (!lineaUsuario.equals("Adios") && lineaUsuario.length() != ValidadorLicencias.LONGITUD_LICENCIA) {
                    System.out.println("Aviso: la licencia introducida tiene " + lineaUsuario.length()
                            + " caracteres (se esperan 32). Se enviará igualmente para verificación.");
                }

                salida.println(lineaUsuario);

                lineaServidor = entrada.readLine();
                if (lineaServidor == null) {
                    System.out.println("El servidor cerró la conexión.");
                    break;
                }

                System.out.println("Servidor: " + lineaServidor);

                if (lineaServidor.equals("Recibido: Adios")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer del servidor: " + e.getMessage());
        } finally {
            try {
                if (entrada != null) entrada.close();
                if (salida != null) salida.close();
                if (socketCliente != null) socketCliente.close();
            } catch (IOException e) {
                System.err.println("Error al cerrar el socket o los flujos: " + e.getMessage());
            }
        }
    }
}

