package org.uniquindio.edu.co.poo.app;

import java.util.Scanner;

public class scannerMascota {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la raza: ");
        String raza = sc.nextLine();

        System.out.print("Ingrese la edad: ");
        byte edad = sc.nextByte();
        sc.nextLine(); // Limpiar el buffer

        System.out.print("Ingrese la especie: ");
        String especie = sc.nextLine();

        System.out.print("Ingrese el codigo de la mascota: ");
        String id = sc.nextLine();

        System.out.println("\nMascota creada:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Raza: " + raza);
        System.out.println("Edad: " + edad);
        System.out.println("Especie: " + especie);
        System.out.println("id: " + id);

        sc.close();
    }
}
