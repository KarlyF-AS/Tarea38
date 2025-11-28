import java.util.Scanner;

public class Eje2 extends Thread{
        static Scanner sc = new Scanner(System.in);

        private int cuentaVocales;
        private int nVocales;
        private final Object lock = new Object();
        static String frase;

        public Eje2(int cuentaVocales, String frase) {
            this.cuentaVocales = cuentaVocales;
            this.frase = frase;
        }
        @Override
        public void run() {
            for (int i = 0; i < frase.length(); i++) {
                synchronized (lock) {
                    cuentaVocales+=nVocales;
                    System.out.println("EL total de vocales encontradas es de: " + nVocales);
                }
            }
        }
        public static void main(String[] args) {
            Thread vocalA = new Thread("a"); //creando los hilos
            Thread vocalE = new Thread("e");
            Thread vocalI = new Thread("i");
            Thread vocalO = new Thread("o");
            Thread vocalU = new Thread("u");

            vocalA.start();//iniciando ejecuci
            vocalE.start();
            vocalI.start();
            vocalO.start();
            vocalU.start();

            System.out.println("Escribe la frase: ");
            String frase = sc.nextLine();
        }
}

