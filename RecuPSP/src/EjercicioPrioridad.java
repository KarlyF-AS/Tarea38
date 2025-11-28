public class EjercicioPrioridad{
    static class Tarea implements Runnable{
        @Override
        public void run() {
            for (int i=0; i<5; i++){
                System.out.println(Thread.currentThread().getName() + "en iteración " + i);
            }
        }
    }

    public static void main(String[] args) {
    Tarea tarea = new Tarea();

    Thread hiloRapido = new Thread(tarea, "Hilo-rapido");
    Thread hiloLento = new Thread(tarea, "Hilo-lento");

    hiloRapido.setPriority(Thread.MAX_PRIORITY);
    hiloLento.setPriority(Thread.MIN_PRIORITY);

    hiloLento.start();
    hiloRapido.start();
    }
}