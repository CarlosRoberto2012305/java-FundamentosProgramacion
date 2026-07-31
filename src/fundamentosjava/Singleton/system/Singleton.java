/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fundamentosjava.Singleton.system;

import fundamentosjava.Singleton.models.Alumno;


/**
 *
 * @author carlo
 */
public class Singleton {
    public static void main (String[] args){
        Alumno alumno1 = new Alumno();
        alumno1.setNombres("Carlos");
        alumno1.setApellidos("Franco");
        alumno1.setEdad(28);
        alumno1.setCarrera("Sistemas");
        System.out.println(alumno1.obtenerCarrera());
    }
}
