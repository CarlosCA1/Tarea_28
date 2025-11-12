import java.io.*;
import java.net.*;

public class Servidor {
    public static void main(String[] args) {
        final int puerto = 6666;

        try (ServerSocket servidor = new ServerSocket(puerto)) {
            System.out.println("Servidor ECO escuchando en el puerto " + puerto + "...");

            while (true) {
                Socket socket = servidor.accept();
                System.out.println("Cliente conectado desde " + socket.getInetAddress());

                new Thread(new GestorClientes(socket)).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}