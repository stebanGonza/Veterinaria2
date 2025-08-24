package org.uniquindio.edu.co.poo.app;

import javax.swing.*;

public class MascotaJOption {
    public static void main(String[] args) {
        // Se solicitan los datos de la mascota mediante cuadros de diálogo
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre:");
        String raza = JOptionPane.showInputDialog("Ingrese la raza:");
        byte edad = Byte.parseByte(JOptionPane.showInputDialog("Ingrese la edad:"));
        String especie = JOptionPane.showInputDialog("Ingrese la especie:");
        String id = JOptionPane.showInputDialog("Ingrese el codigo de la mascota:");

        // Se muestra un resumen de la mascota creada
        String mensaje = "Mascota creada:\n" +
                "Nombre: " + nombre +
                "\nRaza: " + raza +
                "\nEdad: " + edad +
                "\nEspecie: " + especie +
                "\nid: " + id;
        JOptionPane.showMessageDialog(null, mensaje);
    }
}
