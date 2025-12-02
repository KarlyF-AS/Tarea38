// src/servidor/ClienteM.java - YA FUNCIONAL, NO MODIFICAR
package servidor;

import java.io.*;
import java.net.Socket;

public class ClienteM implements Runnable {
    private Socket socket;

    public ClienteM(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {
            String mensaje;
            while ((mensaje = in.readLine()) != null) {
                if (mensaje.equalsIgnoreCase("Adios")) {
                    out.println("Byee");
                    break;
                }
                String respuesta = Protocolo.procesarMensaje(mensaje);
                out.println(respuesta);
            }
        } catch (IOException e) {
            System.out.println("Cliente desconectado.");
        }
    }
}