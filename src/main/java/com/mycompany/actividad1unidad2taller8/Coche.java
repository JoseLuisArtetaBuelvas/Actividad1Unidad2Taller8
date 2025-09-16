/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad2taller8;

/**
 *
 * @author Zaduke
 */
public class Coche extends Vehiculo{
    int numeroDePuertas;
    
    // Método para mostrar información del coche
    void mostrarInformacionCoche() {
        System.out.println("Marca: " + marca);
        System.out.println("Velocidad Máxima: " + velocidadMaxima + " km/h");
        System.out.println("Número de Puertas: " + numeroDePuertas);
    }
}
