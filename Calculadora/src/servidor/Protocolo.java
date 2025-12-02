package servidor;

import java.util.*;

public class Protocolo {

    public static String procesarMensaje(String mensaje) {
        // Limpiar espacios
        mensaje = mensaje.trim();

        // Si contiene operadores matemáticos, evaluar como expresión
        if (mensaje.contains("+") || mensaje.contains("-") ||
                mensaje.contains("*") || mensaje.contains("/") ||
                mensaje.contains("(") || mensaje.contains(")") ||
                // También detectar si empieza con número (expresión matemática)
                Character.isDigit(mensaje.charAt(0)) || mensaje.charAt(0) == '(') {

            try {
                double resultado = evaluarExpresion(mensaje);
                return "OK " + resultado;
            } catch (Exception e) {
                return "ERROR ExpresionInvalida: " + e.getMessage();
            }
        }

        // Mantener el protocolo original
        String[] partes = mensaje.split(" ");

        if (partes.length < 2) {
            return "ERROR FormatoInvalido";
        }

        String operacion = partes[0].toUpperCase();

        try {
            switch (operacion) {
                case "SUMA":
                case "RESTA":
                case "MULT":
                case "DIV":
                    if (partes.length != 3) return "ERROR ArgumentosInvalidos";
                    double a = Double.parseDouble(partes[1]);
                    double b = Double.parseDouble(partes[2]);
                    return "OK " + OperacionesM.operacionBasica(operacion, a, b);

                case "SIN":
                case "COS":
                case "TAN":
                    if (partes.length != 2) return "ERROR ArgumentosInvalidos";
                    double ang = Double.parseDouble(partes[1]);
                    return "OK " + OperacionesM.operacionTrig(operacion, ang);

                default:
                    return "ERROR OperacionDesconocida";
            }

        } catch (NumberFormatException e) {
            return "ERROR NoEsNumero";
        }
    }

    // Método para evaluar expresiones matemáticas
    private static double evaluarExpresion(String expr) throws Exception {
        // Eliminar espacios
        expr = expr.replaceAll("\\s+", "");

        // Convertir de infija a postfija
        List<String> postfix = infijaAPostfija(expr);

        // Evaluar expresión postfija
        return evaluarPostfija(postfix);
    }

    // Convertir de infija a postfija usando Shunting Yard
    private static List<String> infijaAPostfija(String expr) throws Exception {
        List<String> output = new ArrayList<>();
        Stack<Character> ops = new Stack<>();
        int i = 0;

        while (i < expr.length()) {
            char c = expr.charAt(i);

            if (Character.isDigit(c) || c == '.') {
                StringBuilder num = new StringBuilder();
                while (i < expr.length() &&
                        (Character.isDigit(expr.charAt(i)) || expr.charAt(i) == '.')) {
                    num.append(expr.charAt(i++));
                }
                output.add(num.toString());
                continue;
            } else if (c == '(') {
                ops.push(c);
            } else if (c == ')') {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    output.add("" + ops.pop());
                }
                if (ops.isEmpty()) throw new Exception("Paréntesis desbalanceados");
                ops.pop(); // eliminar '('
            } else if ("+-*/".indexOf(c) != -1) {
                while (!ops.isEmpty() && precedencia(ops.peek()) >= precedencia(c)) {
                    output.add("" + ops.pop());
                }
                ops.push(c);
            } else {
                throw new Exception("Caracter inválido: " + c);
            }
            i++;
        }

        while (!ops.isEmpty()) {
            if (ops.peek() == '(') throw new Exception("Paréntesis desbalanceados");
            output.add("" + ops.pop());
        }

        return output;
    }

    private static int precedencia(char op) {
        return switch (op) {
            case '+', '-' -> 1;
            case '*', '/' -> 2;
            default -> 0;
        };
    }

    // Evaluar expresión en postfija
    private static double evaluarPostfija(List<String> postfix) throws Exception {
        Stack<Double> stack = new Stack<>();

        for (String token : postfix) {
            if (token.matches("\\d+(\\.\\d+)?")) {
                stack.push(Double.parseDouble(token));
            } else {
                if (stack.size() < 2) throw new Exception("Expresión inválida");
                double b = stack.pop();
                double a = stack.pop();
                switch (token) {
                    case "+" -> stack.push(a + b);
                    case "-" -> stack.push(a - b);
                    case "*" -> stack.push(a * b);
                    case "/" -> {
                        if (b == 0) throw new ArithmeticException("División por cero");
                        stack.push(a / b);
                    }
                    default -> throw new Exception("Operador desconocido: " + token);
                }
            }
        }

        if (stack.size() != 1) throw new Exception("Expresión inválida");
        return stack.pop();
    }
}