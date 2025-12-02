package cliente;

import java.io.*;
import java.net.Socket;

public class Conexion implements Closeable {
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private boolean conectado = false;

    public Conexion() throws IOException {
        try {
            socket = new Socket("localhost", 5000);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            conectado = true;
        } catch (IOException e) {
            conectado = false;
            throw e;
        }
    }

    public String enviar(String mensaje) throws IOException {
        if (!conectado) {
            throw new IOException("No conectado al servidor");
        }
        out.println(mensaje);
        return in.readLine();
    }

    public void cerrar() throws IOException {
        try {
            if (out != null) out.println("Adios");
        } catch (Exception e) {
            // Ignorar
        }
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            // Ignorar
        }
        conectado = false;
    }

    @Override
    public void close() throws IOException {
        cerrar();
    }

    public boolean isConectado() {
        return conectado;
    }
}