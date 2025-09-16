/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividad1unidad2taller8;

/**
 *
 * @author Zaduke
 */
public class Actividad1Unidad2Taller8 {

    public static void main(String[] args) {
        System.out.println("========== EJERCICIO 1: VEHÍCULO Y COCHE ==========");
        Vehiculo vehiculo1 = new Vehiculo();
        vehiculo1.marca = "Toyota";
        vehiculo1.velocidadMaxima = 180;
        vehiculo1.mostrarInformacion();
        
        System.out.println("\n--- Información del Coche ---");
        Coche coche1 = new Coche();
        coche1.marca = "Honda";
        coche1.velocidadMaxima = 200;
        coche1.numeroDePuertas = 4;
        coche1.mostrarInformacionCoche();
        
        System.out.println("\n========== EJERCICIO 2: PERSONA Y ESTUDIANTE ==========");
        Estudiante estudiante1 = new Estudiante();
        estudiante1.nombre = "Ana Silva";
        estudiante1.edad = 19;
        estudiante1.matricula = "2024002";
        estudiante1.mostrarDetalles();
        
        System.out.println("\n========== EJERCICIO 3: EMPLEADO Y GERENTE ==========");
        Empleado empleado1 = new Empleado();
        empleado1.nombre = "Pedro Martínez";
        empleado1.salario = 45000;
        empleado1.mostrarDetalles();
        
        System.out.println("\n--- Información del Gerente ---");
        Gerente gerente1 = new Gerente();
        gerente1.nombre = "Laura Rodríguez";
        gerente1.salario = 75000;
        gerente1.departamento = "Marketing";
        gerente1.mostrarDetalles();
        
        System.out.println("\n========== EJERCICIO 4: EJEMPLO DE ACCESO CORRECTO ==========");
        ClaseDerivada derivada = new ClaseDerivada();
        derivada.intentarAcceso();
    }
}
