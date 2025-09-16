/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad2taller8;

/**
 *
 * @author Zaduke
 */
public class PruebaEstudiante {
    public static void main(String[] args) {
        // Crear objeto Estudiante
        Estudiante estudiante1 = new Estudiante();
        estudiante1.nombre = "Juan Pérez";
        estudiante1.edad = 20;
        estudiante1.matricula = "2024001";
        
        System.out.println("=== INFORMACIÓN DEL ESTUDIANTE ===");
        estudiante1.mostrarDetalles();
    }

}
