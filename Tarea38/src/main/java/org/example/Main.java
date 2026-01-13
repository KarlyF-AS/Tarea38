package org.example;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Crea una contraseña:");
        String contrasena = sc.nextLine();

        try {
            //Instanciar hash
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            //Cargar datos
            md.update(contrasena.getBytes());
            byte[] resumen = md.digest();

            String hex = HexFormat.of().formatHex(resumen);


            System.out.println("Contraseña guardada con éxito.");
            System.out.println("Usuario resgistrado. Inicie sesión para probar.");

            System.out.println("Ingrese su contraseña:");
            String intento = sc.nextLine();


            MessageDigest md2 = MessageDigest.getInstance("SHA-256");

            md2.update(intento.getBytes());
            byte[] resumen2 = md2.digest();

            String hex2 = HexFormat.of().formatHex(resumen2);

            //comparando
            if (hex.equals(hex2)){
                System.out.println("ACCESO CONCEDIDO");
            } else {
                System.out.println("ERROR: Credenciales inválidas");
            }

        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }
}