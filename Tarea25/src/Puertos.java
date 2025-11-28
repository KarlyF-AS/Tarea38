public class Puertos {
    Puertos(String ip, int port){

        try {
            Puertos socket = new Puertos()
            System.out.println("Conectado a: " + socket.getInetAddress());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
