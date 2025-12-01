package cliente;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Interfaz extends Application {

    private TextField pantalla;
    private String operacion = "";
    private String operando1 = "";
    private String operando2 = "";

    private Conexion conexion;

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Intentar conectar con servidor
        try {
            conexion = new Conexion();
        } catch (Exception e) {
            System.out.println("No se pudo conectar al servidor");
        }

        // Pantalla
        pantalla = new TextField();
        pantalla.setEditable(false);
        pantalla.setFont(Font.font(32));
        pantalla.setAlignment(Pos.CENTER_RIGHT);
        pantalla.setStyle("-fx-background-color: black; -fx-text-fill: lime; -fx-background-radius: 10;");

        // Panel de botones
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        String[][] botones = {
                {"C", "SIN", "COS", "TAN"},
                {"7", "8", "9", "DIV"},
                {"4", "5", "6", "MULT"},
                {"1", "2", "3", "RESTA"},
                {"0", ".", "=", "SUMA"}
        };

        for (int i = 0; i < botones.length; i++) {
            for (int j = 0; j < botones[i].length; j++) {
                Button btn = crearBoton(botones[i][j]);
                grid.add(btn, j, i);
            }
        }

        VBox root = new VBox(20, pantalla, grid);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #222;"); // Fondo oscuro
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 350, 500);
        primaryStage.setTitle("Calculadora Moderna");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Button crearBoton(String texto) {
        Button btn = new Button(texto);
        btn.setFont(Font.font(20));
        btn.setPrefSize(70, 70);
        btn.setStyle(
                "-fx-background-radius: 20;" +
                        "-fx-background-color: " + (texto.matches("[0-9\\.]") ? "#555" : "#FF8C00") + ";" +
                        "-fx-text-fill: white;"
        );

        btn.setOnAction(e -> botonPresionado(texto));
        return btn;
    }

    private void botonPresionado(String texto) {
        switch (texto) {
            case "=":
                enviarOperacion();
                break;
            case "C":
                operando1 = "";
                operando2 = "";
                operacion = "";
                pantalla.setText("");
                break;
            case "SUMA":
            case "RESTA":
            case "MULT":
            case "DIV":
            case "SIN":
            case "COS":
            case "TAN":
                if (!operando1.isEmpty() && operando2.isEmpty()) {
                    operacion = texto;
                    pantalla.setText(operando1 + " " + operacion + " ");
                }
                break;
            default:
                if (operacion.isEmpty()) {
                    operando1 += texto;
                    pantalla.setText(operando1);
                } else {
                    operando2 += texto;
                    pantalla.setText(operando1 + " " + operacion + " " + operando2);
                }
        }
    }

    private void enviarOperacion() {
        try {
            if (conexion != null) {
                String mensaje = operacion + " " + operando1 + (operando2.isEmpty() ? "" : " " + operando2);
                String respuesta = conexion.enviar(mensaje);
                pantalla.setText(respuesta);

                operando1 = respuesta;
                operando2 = "";
                operacion = "";
            }
        } catch (Exception e) {
            pantalla.setText("ERROR");
            operando1 = "";
            operando2 = "";
            operacion = "";
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
