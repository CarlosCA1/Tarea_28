import java.io.*;
import java.net.*;

public class Cliente {
    public static void main(String[] args) {
        final String host = "localhost";
        final int puerto = 6666;

        try (Socket socket = new Socket(host, puerto);
             BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true)) {

            System.out.println("Conectado al servidor ECO en el puerto " + puerto);
            System.out.println("Escribe mensajes (adios para salir):");

            String texto;
            while (true) {
                System.out.print("> ");
                texto = teclado.readLine();

                salida.println(texto);

                if (texto.equals("adios")) {
                    System.out.println("Cerrando conexión...");
                    break;
                }

                String respuesta = entrada.readLine();
                System.out.println("Servidor: " + respuesta);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}