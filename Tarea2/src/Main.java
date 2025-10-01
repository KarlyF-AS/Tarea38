import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Runtime runtime = Runtime.getRuntime();
        long memoriaTotal = runtime.totalMemory();
        long memoriaUso= memoriaTotal - memoriaLibre;

        System.out.printf("La memoria total es:" + memoriaTotal / (1024 * 1024)+ " MiB");

        long memoriaLibre = runtime.freeMemory();
        System.out.printf("\nLa memoria restante/libre es de:" + memoriaLibre / (1024*1024)+ " MiB");
        System.out.printf("La memoria usada es de:" + (memoriaTotal - memoriaLibre) / (1024*1024)+ " MiB");

        int procesadores = runtime.availableProcessors();
        System.out.printf("Número de procesadores disponibles para la JVM: %d%n", procesadores);

        System.out.println("Propiedades del sistema y sus valores:");
        System.getProperties().forEach((k, v) -> System.out.println(k + ": " + v));
    }
}