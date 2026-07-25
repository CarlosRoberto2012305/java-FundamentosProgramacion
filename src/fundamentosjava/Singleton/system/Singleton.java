/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fundamentosjava.Singleton.system;

import fundamentosjava.Singleton.models.Alumno;
import fundamentosjava.Singleton.models.Persona;

/**
 *
 * @author carlo
 */
public class Singleton {
    public static void main (String[] args){
        Alumno alumno1 = new Alumno();
        alumno1.nombres="Carlos";
        alumno1.apellidos="Franco";
        alumno1.edad = 28;
        alumno1.carrera= "Informatica";
        /*Persona persona = new Persona();
        persona.nombres="carlos";
        persona.apellidos="Franco";
        persona.edad = 28;*/
    }
}
