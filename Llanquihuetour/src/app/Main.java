/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package app;

import model.*;

public class Main {

    public static void main(String[] args) {

        // Crear direcciones
        Direccion dir1 = new Direccion("Costanera 450", "Puerto Varas", "Los Lagos");
        Direccion dir2 = new Direccion("O'Higgins 123", "Llanquihue", "Los Lagos");

        // Crear personas
        Persona cliente = new Persona("12345678-9", "Fernanda López", dir1);

        Empleado guia = new Empleado("98765432-1", "Juan Pérez", dir2, "Guía");
        Empleado admin = new Empleado("11222333-4", "Ana María", dir1, "Secretaria");

        // Mostrar por consola
        System.out.println(cliente);
        System.out.println(guia);
        System.out.println(admin);
    }
}
