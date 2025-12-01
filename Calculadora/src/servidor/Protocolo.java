package servidor;

public class Protocolo {

    public static String procesarMensaje(String mensaje) {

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
}
