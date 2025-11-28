import java.util.Scanner;

public class ContadorDeVocales {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe un texto: ");
        String texto = sc.nextLine();
        sc.close();

        // Objeto que contiene la variable compartida y su método sincronizado
        TotalVocales totalCompartido = new TotalVocales();

        ContadorVocal hiloA = new ContadorVocal('a', texto, totalCompartido);
        ContadorVocal hiloE = new ContadorVocal('e', texto, totalCompartido);
        ContadorVocal hiloI = new ContadorVocal('i', texto, totalCompartido);
        ContadorVocal hiloO = new ContadorVocal('o', texto, totalCompartido);
        ContadorVocal hiloU = new ContadorVocal('u', texto, totalCompartido);

        hiloA.setName("Hilo-A");
        hiloE.setName("Hilo-E");
        hiloI.setName("Hilo-I");
        hiloO.setName("Hilo-O");
        hiloU.setName("Hilo-U");

        hiloA.start();
        hiloE.start();
        hiloI.start();
        hiloO.start();
        hiloU.start();

        try {
            hiloA.join();
            hiloE.join();
            hiloI.join();
            hiloO.join();
            hiloU.join();
        } catch (InterruptedException e) {
            System.out.println("Error al esperar los hilos: " + e.getMessage());
        }

        System.out.println("\nTotal de vocales encontradas: " + totalCompartido.getTotal());
    }
}
