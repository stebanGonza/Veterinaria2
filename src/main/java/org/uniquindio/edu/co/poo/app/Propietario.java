package org.uniquindio.edu.co.poo.app;

import javax.swing.*;
import java.util.Scanner;

public class Propietario {
    public static void main (String[] args) {

        String nombre;
        nombre = JOptionPane.showInputDialog("Ingrese el nombre");
        String numero;
        numero = JOptionPane.showInputDialog("Ingrese el numero");
        String direccion    ;
        direccion = JOptionPane.showInputDialog("Ingrese su direccion");
        String frase = "Mascota de Steban";
        Object [] propietario = new String[4];

        propietario[0] = nombre;
        propietario[1] = numero;
        propietario[2] = direccion;





        Scanner scan = new Scanner(frase);




        JOptionPane.showMessageDialog(null, "nombre: "+ nombre + " \nnumero: " + numero + "direccion: " + direccion);
        System.out.println(scan.next());
        System.out.println(scan.next());
        System.out.println(scan.next());


    }
}