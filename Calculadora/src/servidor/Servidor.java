package servidor;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

    public static void main(String[] args) {

        System.out.println("Servidor iniciado en puerto 5000...");

        try (ServerSocket serverSocket = new ServerSocket(5000)) {

            while (true) {
                Socket cliente = serverSocket.accept();
                System.out.println("Cliente conectado: " + cliente.getInetAddress());

                // Nivel 2: un hilo por cliente
                ClienteM handler = new ClienteM(cliente);
                new Thread(handler).start();
            }

        } catch (IOException e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }
}
