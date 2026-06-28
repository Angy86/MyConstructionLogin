package cl.iplacex.myconstruction;

import java.util.Scanner;

public class LoginApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String usuarioCorrecto = "admin";
        String claveCorrecta = "1234";

        System.out.println("=================================");
        System.out.println(" SISTEMA LOGIN MY CONSTRUCTION");
        System.out.println("=================================");

        System.out.print("Ingrese usuario: ");
        String usuario = scanner.nextLine();

        System.out.print("Ingrese contraseña: ");
        String clave = scanner.nextLine();

        if (usuario.equals(usuarioCorrecto) && clave.equals(claveCorrecta)) {
            System.out.println("Acceso correcto. Bienvenido al sistema My Construction.");
        } else {
            System.out.println("Acceso denegado. Usuario o contraseña incorrectos.");
        }

        scanner.close();
    }
}