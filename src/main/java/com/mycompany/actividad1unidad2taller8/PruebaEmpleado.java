/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad2taller8;

/**
 *
 * @author Zaduke
 */
public class PruebaEmpleado {
    public static void main(String[] args) {
        // Crear objeto Empleado
        Empleado empleado1 = new Empleado();
        empleado1.nombre = "María García";
        empleado1.salario = 50000;
        
        // Crear objeto Gerente
        Gerente gerente1 = new Gerente();
        gerente1.nombre = "Carlos López";
        gerente1.salario = 80000;
        gerente1.departamento = "Ventas";
        
        System.out.println("=== INFORMACIÓN DEL EMPLEADO ===");
        empleado1.mostrarDetalles();
        
        System.out.println("\n=== INFORMACIÓN DEL GERENTE ===");
        gerente1.mostrarDetalles();
    }
}
