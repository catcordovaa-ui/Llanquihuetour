/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author catac
 */


public class Empleado extends Persona {

    private String cargo;

    public Empleado(String rut, String nombre, Direccion direccion, String cargo) {
        super(rut, nombre, direccion);
        this.cargo = cargo;
    }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    @Override
    public String toString() {
        return super.toString() + " - " + cargo;
    }
}
    

