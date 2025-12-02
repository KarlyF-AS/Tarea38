package cliente;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;

public class Interfaz extends JFrame {

    // Componentes de la interfaz
    private JTextField pantalla;
    private JLabel estadoLabel;

    // Variables para el cálculo
    private StringBuilder expresion = new StringBuilder();
    private double memoria = 0;

    // Conexión al servidor
    private Conexion conexion;
    private boolean conectado = false;

    // Colores personalizados
    private final Color COLOR_FONDO = new Color(45, 45, 45);
    private final Color COLOR_PANTALLA = new Color(4, 14, 4);
    private final Color COLOR_TEXTO = new Color(205, 16, 16);
    private final Color COLOR_NUMEROS = new Color(80, 80, 80);
    private final Color COLOR_OPERADORES = new Color(255, 149, 0);
    private final Color COLOR_FUNCIONES = new Color(60, 60, 60);
    private final Color COLOR_ESPECIALES = new Color(50, 50, 50);

    public Interfaz() {
        // Configurar ventana principal
        setTitle("Calculadora Cliente-Servidor");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Intentar conectar al servidor
        conectarServidor();

        // Crear interfaz
        inicializarInterfaz();

        // Ajustar tamaño y centrar
        pack();
        setLocationRelativeTo(null);
    }

    private void conectarServidor() {
        try {
            conexion = new Conexion();
            conectado = true;
            System.out.println("Conectado al servidor");
        } catch (IOException e) {
            conectado = false;
            System.out.println("No se pudo conectar al servidor: " + e.getMessage());
        }
    }

    private void inicializarInterfaz() {
        // Panel principal con borde
        JPanel mainPanel = new JPanel(new BorderLayout(0, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(COLOR_FONDO);

        // ========== PANEL SUPERIOR (Pantalla y estado) ==========
        JPanel topPanel = new JPanel(new BorderLayout(0, 5));
        topPanel.setBackground(COLOR_FONDO);

        // Pantalla de visualización
        pantalla = new JTextField();
        pantalla.setEditable(false);
        pantalla.setFont(new Font("Segoe UI", Font.BOLD, 28));
        pantalla.setHorizontalAlignment(JTextField.RIGHT);
        pantalla.setBackground(COLOR_PANTALLA);
        pantalla.setForeground(Color.WHITE);
        pantalla.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 70, 70), 2),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        pantalla.setPreferredSize(new Dimension(350, 70));

        // Label de estado (conexión)
        estadoLabel = new JLabel(conectado ? "Conectado" : "Sin conexión");
        estadoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        estadoLabel.setForeground(conectado ? new Color(0, 200, 0) : Color.RED);
        estadoLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        topPanel.add(pantalla, BorderLayout.CENTER);
        topPanel.add(estadoLabel, BorderLayout.SOUTH);

        // ========== PANEL DE BOTONES ==========
        JPanel botonesPanel = new JPanel(new GridLayout(5, 4, 5, 5));
        botonesPanel.setBackground(COLOR_FONDO);
        botonesPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        // Definir botones EXACTAMENTE como en la imagen
        String[][] botones = {
                {"C", "(", ")", "/"},
                {"7", "8", "9", "X"},
                {"1", "2", "3", "-"},
                {"0", ".", "=", "+"}
        };

        // Crear y agregar botones
        for (int fila = 0; fila < botones.length; fila++) {
            for (int col = 0; col < botones[fila].length; col++) {
                String texto = botones[fila][col];
                JButton boton = crearBotonEstilizado(texto, fila, col);
                botonesPanel.add(boton);
            }
        }

        // ========== BOTONES ADICIONALES (Funciones trigonométricas) ==========
        JPanel funcionesPanel = new JPanel(new GridLayout(1, 4, 5, 5));
        funcionesPanel.setBackground(COLOR_FONDO);
        funcionesPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        String[] funciones = {"SIN", "COS", "TAN", "/"};

        for (String func : funciones) {
            JButton btn = crearBotonEstilizado(func, -1, -1);
            if (func.equals("/")) {
                btn.setBackground(COLOR_OPERADORES);
            }
            funcionesPanel.add(btn);
        }

        // ========== PANEL DE ENVÍO AL SERVIDOR ==========
        JPanel enviarPanel = new JPanel(new BorderLayout(5, 0));
        enviarPanel.setBackground(COLOR_FONDO);
        enviarPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        JButton btnEnviar = new JButton("Enviar al Servidor");
        btnEnviar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnEnviar.setBackground(new Color(0, 120, 215));
        btnEnviar.setForeground(Color.WHITE);
        btnEnviar.setFocusPainted(false);
        btnEnviar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 100, 200), 1),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        btnEnviar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEnviar.addActionListener(e -> enviarAlServidor());

        // Efecto hover para botón de enviar
        btnEnviar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnEnviar.setBackground(new Color(0, 140, 240));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnEnviar.setBackground(new Color(0, 120, 215));
            }
        });

        // Botón para reconectar
        JButton btnReconectar = new JButton("⟳");
        btnReconectar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnReconectar.setBackground(new Color(60, 60, 60));
        btnReconectar.setForeground(Color.WHITE);
        btnReconectar.setFocusPainted(false);
        btnReconectar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        btnReconectar.setToolTipText("Reconectar al servidor");
        btnReconectar.addActionListener(e -> reconectarServidor());

        enviarPanel.add(btnEnviar, BorderLayout.CENTER);
        enviarPanel.add(btnReconectar, BorderLayout.EAST);

        // ========== ENSAMBLAJE FINAL ==========
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(botonesPanel, BorderLayout.CENTER);
        mainPanel.add(funcionesPanel, BorderLayout.SOUTH);

        // Panel contenedor para organizar mejor
        JPanel containerPanel = new JPanel(new BorderLayout());
        containerPanel.setBackground(COLOR_FONDO);
        containerPanel.add(mainPanel, BorderLayout.CENTER);
        containerPanel.add(enviarPanel, BorderLayout.SOUTH);

        setContentPane(containerPanel);
    }

    private JButton crearBotonEstilizado(String texto, int fila, int columna) {
        JButton boton = new JButton(texto);

        // Configurar fuente
        boton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Configurar color según tipo de botón
        Color colorFondo;

        if (texto.matches("[0-9.]")) {
            colorFondo = COLOR_NUMEROS;  // Números
        } else if (texto.equals("=") || texto.equals("+") || texto.equals("X") ||
                texto.equals("/") || texto.equals("✓")) {
            colorFondo = COLOR_OPERADORES;  // Operadores
        } else if (texto.equals("C") || texto.equals("CE") ||
                texto.equals("RM") || texto.equals("M+") || texto.equals("M-")) {
            colorFondo = COLOR_ESPECIALES;  // Funciones especiales
        } else if (texto.equals("SIN") || texto.equals("COS") || texto.equals("TAN")) {
            colorFondo = new Color(100, 100, 180);  // Funciones trigonométricas
        } else {
            colorFondo = COLOR_FUNCIONES;
        }

        boton.setBackground(colorFondo);
        boton.setForeground(Color.WHITE);

        // Borde personalizado
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(colorFondo.darker(), 2),
                BorderFactory.createEmptyBorder(12, 0, 12, 0)
        ));

        // Efectos hover (brillo al pasar el mouse)
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(colorFondo.brighter());
                boton.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(colorFondo.brighter().darker(), 2),
                        BorderFactory.createEmptyBorder(12, 0, 12, 0)
                ));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(colorFondo);
                boton.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(colorFondo.darker(), 2),
                        BorderFactory.createEmptyBorder(12, 0, 12, 0)
                ));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                boton.setBackground(colorFondo.darker());
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                boton.setBackground(colorFondo.brighter());
            }
        });

        // Acción del botón
        boton.addActionListener(e -> procesarBoton(texto));

        return boton;
    }

    private void procesarBoton(String texto) {
        switch (texto) {
            case "C":
                expresion.setLength(0);
                pantalla.setText("");
                break;

            case "CE":
                if (expresion.length() > 0) {
                    expresion.deleteCharAt(expresion.length() - 1);
                    pantalla.setText(expresion.toString());
                }
                break;

            case "=":
                calcularResultado();
                break;

            case "RM": // Recuperar de memoria
                expresion.append(memoria);
                pantalla.setText(expresion.toString());
                break;

            case "M+": // Sumar a memoria
                try {
                    if (expresion.length() > 0) {
                        String resultado = calcularLocalmente(expresion.toString());
                        if (resultado.startsWith(" ")) {
                            double valor = Double.parseDouble(resultado.substring(3));
                            memoria += valor;
                            pantalla.setText("M+ " + valor);
                            expresion.setLength(0);
                        }
                    }
                } catch (Exception e) {
                    pantalla.setText("Error M+");
                }
                break;

            case "M-": // Restar de memoria
                try {
                    if (expresion.length() > 0) {
                        String resultado = calcularLocalmente(expresion.toString());
                        if (resultado.startsWith(" ")) {
                            double valor = Double.parseDouble(resultado.substring(3));
                            memoria -= valor;
                            pantalla.setText("M- " + valor);
                            expresion.setLength(0);
                        }
                    }
                } catch (Exception e) {
                    pantalla.setText("Error M-");
                }
                break;

            case "X": // Multiplicación
                expresion.append("*");
                pantalla.setText(expresion.toString());
                break;

            case "✓": // Raíz cuadrada (sqrt)
                expresion.append("sqrt(");
                pantalla.setText(expresion.toString());
                break;

            case "SIN":
                expresion.append("SIN ");
                pantalla.setText(expresion.toString());
                break;

            case "COS":
                expresion.append("COS ");
                pantalla.setText(expresion.toString());
                break;

            case "TAN":
                expresion.append("TAN ");
                pantalla.setText(expresion.toString());
                break;

            default:
                expresion.append(texto);
                pantalla.setText(expresion.toString());
                break;
        }
    }

    private void calcularResultado() {
        if (expresion.length() == 0) return;

        String expresionStr = expresion.toString();

        if (conectado) {
            // Enviar al servidor
            enviarAlServidor();
        } else {
            // Calcular localmente (fallback)
            String resultado = calcularLocalmente(expresionStr);
            pantalla.setText(resultado);

            if (resultado.startsWith(" ")) {
                expresion.setLength(0);
                expresion.append(resultado.substring(3));
            }
        }
    }

    private String calcularLocalmente(String expr) {
        try {
            // Conversión simple para formato del protocolo
            expr = expr.trim();

            // Para expresiones como "SIN 90"
            if (expr.toUpperCase().startsWith("SIN ") ||
                    expr.toUpperCase().startsWith("COS ") ||
                    expr.toUpperCase().startsWith("TAN ")) {

                String[] partes = expr.split(" ");
                if (partes.length == 2) {
                    double angulo = Double.parseDouble(partes[1]);
                    double rad = Math.toRadians(angulo);

                    if (partes[0].equalsIgnoreCase("SIN")) {
                        return " " + Math.sin(rad);
                    } else if (partes[0].equalsIgnoreCase("COS")) {
                        return " " + Math.cos(rad);
                    } else if (partes[0].equalsIgnoreCase("TAN")) {
                        return " " + Math.tan(rad);
                    }
                }
            }

            // Para operaciones básicas
            if (expr.contains("+") || expr.contains("-") ||
                    expr.contains("*") || expr.contains("/")) {

                // Evaluación simple (para demostración)
                // En un caso real, necesitarías un evaluador de expresiones
                return " " + evalSimple(expr);
            }

            return "ERROR ExpresionLocal";

        } catch (Exception e) {
            return "ERROR Local: " + e.getMessage();
        }
    }

    private double evalSimple(String expr) throws Exception {
        // Evaluador muy simple para demostración
        // NOTA: Esto es básico, no maneja precedencia completa

        expr = expr.replaceAll("\\s+", "");

        if (expr.contains("+")) {
            String[] partes = expr.split("\\+");
            return Double.parseDouble(partes[0]) + Double.parseDouble(partes[1]);
        } else if (expr.contains("-")) {
            String[] partes = expr.split("\\-");
            return Double.parseDouble(partes[0]) - Double.parseDouble(partes[1]);
        } else if (expr.contains("*")) {
            String[] partes = expr.split("\\*");
            return Double.parseDouble(partes[0]) * Double.parseDouble(partes[1]);
        } else if (expr.contains("/")) {
            String[] partes = expr.split("\\/");
            double divisor = Double.parseDouble(partes[1]);
            if (divisor == 0) throw new ArithmeticException("División por cero");
            return Double.parseDouble(partes[0]) / divisor;
        }

        return Double.parseDouble(expr);
    }

    private void enviarAlServidor() {
        if (!conectado) {
            JOptionPane.showMessageDialog(this,
                    "No hay conexión con el servidor.\n" +
                            "Presione ⟳ para reconectar.",
                    "Error de Conexión",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (expresion.length() == 0) {
            pantalla.setText("Ingrese una expresión");
            return;
        }

        try {
            String respuesta = conexion.enviar(expresion.toString());
            pantalla.setText(respuesta);

            if (respuesta.startsWith(" ")) {
                expresion.setLength(0);
                expresion.append(respuesta.substring(3));
            }

        } catch (IOException e) {
            pantalla.setText("Error de conexión");
            conectado = false;
            estadoLabel.setText("✗ Sin conexión");
            estadoLabel.setForeground(Color.RED);
        }
    }

    private void reconectarServidor() {
        try {
            if (conexion != null) {
                conexion.close();
            }
            conexion = new Conexion();
            conectado = true;
            estadoLabel.setText("✓ Conectado");
            estadoLabel.setForeground(new Color(0, 200, 0));
            pantalla.setText("Reconectado exitosamente");
        } catch (IOException e) {
            conectado = false;
            estadoLabel.setText("✗ Sin conexión");
            estadoLabel.setForeground(Color.RED);
            pantalla.setText("Error al reconectar");
        }
    }

    // Método principal para ejecutar la aplicación
    public static void main(String[] args) {
        // Configurar Look and Feel para una apariencia moderna
        try {
            // Usar el Look and Feel básico de Java (Metal)
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");

            // O deshabilitar completamente la pintura del sistema
            UIManager.put("Button.contentAreaFilled", false);
            UIManager.put("Button.borderPainted", false);
            UIManager.put("Button.focusPainted", false);
            UIManager.put("Button.opaque", true);

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Ejecutar en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            Interfaz calculadora = new Interfaz();
            calculadora.setVisible(true);
        });
    }
}