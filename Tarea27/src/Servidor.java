import java.io.*;
import java.net.*;

public class Servidor{
    private Socket socket;

    public Servidor(Socket socket) {
        this.socket = socket;
    }
    @Override
        public void run(){
            try (
                // Crear streams
                BufferedReader lector = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter escritor = new PrintWriter(socket.getOutputStream(), true);
            ){


                while (true){
                    // Crear socket servidor en puerto 6666
                    ServerSocket servidor = new ServerSocket(6666);
                    System.out.println("Servidor multihilos esperando clientes...");
                    // Aceptar conexión
                    Socket socket = servidor.accept();
                    System.out.println("Cliente conectado");

                    //Crea un hilo
                    Servidor hilo = new Servidor(socket);
                    hilo.start();

                    // Bucle de comunicación
                    String mensaje;
                    while ((mensaje = lector.readLine()) != null) {
                        if (mensaje.equalsIgnoreCase("adios")) {
                            break;
                        }
                        escritor.println("ECO: " + mensaje);
                    }
                    // Cerrar conexiones
                    servidor.close();
                    socket.close();

                }
            } catch (IOException e) {
                System.out.println("Error con cliente: " + e.getMessage());
            }finally {
                try {
                    System.out.println("Cliente desconectado");
                }catch (IOException e){
                    e.printStackTrace();
                }
            }
        }
 }