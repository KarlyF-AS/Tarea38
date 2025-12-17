package eje1;

public class Main {
    public static void main(String[] args) {

        //Creamos hilos
        eje1 hilo1 = new eje1("Rueda Delantera Izquierda");
        eje1 hilo2 = new eje1("Rueda Trasera Izquierda");
        eje1 hilo3 = new eje1("Rueda Delantera Derecha");
        eje1 hilo4 = new eje1("Rueda Trasera Derecha");

        hilo1.start();
        hilo2.start();
        hilo3.start();
        hilo4.start();
        try {
            hilo1.join();
            hilo2.join();
            hilo3.join();
            hilo4.join();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("¡Coche listo! SAL, SAL, SAL");
    }
}
