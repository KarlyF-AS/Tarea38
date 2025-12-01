package servidor;

public class OperacionesM {

    public static double operacionBasica(String op, double a, double b) {

        return switch (op) {
            case "SUMA" -> a + b;
            case "RESTA" -> a - b;
            case "MULT" -> a * b;
            case "DIV" -> {
                if (b == 0) throw new ArithmeticException("División por cero");
                yield a / b;
            }
            default -> 0;
        };
    }

    public static double operacionTrig(String op, double angulo) {

        double rad = Math.toRadians(angulo);

        return switch (op) {
            case "SIN" -> Math.sin(rad);
            case "COS" -> Math.cos(rad);
            case "TAN" -> Math.tan(rad);
            default -> 0;
        };
    }
}
