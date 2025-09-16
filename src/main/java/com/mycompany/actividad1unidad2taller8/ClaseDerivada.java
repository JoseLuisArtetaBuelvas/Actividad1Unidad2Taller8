/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad2taller8;

/**
 *
 * @author Zaduke
 */
public class ClaseDerivada extends ClaseBase{
        public void intentarAcceso() {
        // ESTO CAUSARÁ ERROR DE COMPILACIÓN
        // System.out.println(atributoPrivado); // Error: atributoPrivado es private
        
        // La forma correcta es usar el método público de la clase base
        mostrarAtributo();
    }

}
