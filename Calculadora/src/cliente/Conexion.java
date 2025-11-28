package cliente;

import java.io.*;
import java.net.Socket;

public class Conexion {

    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;

    public Conexion() throws IOException {
        socket = new Socket("localhost", 5000);
        out = new PrintWriter(socket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    }

    public String enviar(String mensaje) throws IOException {
        out.println(mensaje);
        return in.readLine();
    }

    public void cerrar() throws IOException {
        enviar("Adios");
        socket.close();
    }
}
