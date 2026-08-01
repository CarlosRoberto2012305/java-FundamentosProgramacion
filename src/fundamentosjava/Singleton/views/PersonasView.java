/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fundamentosjava.Singleton.views;

import fundamentosjava.Singleton.models.Alumno;
import java.util.Scanner;

/**
 *
 * @author carlo
 */
public class PersonasView {
    private Scanner leer = new Scanner(System.in);
    private Alumno alumno = new Alumno();
    
    public PersonasView(){
    }
    
    public Alumno crearAlumno(){
        System.out.println("Ingrese los datos solicitados");
        System.out.println("Ingrese nombres");
        alumno.setNombres(leer.nextLine());
        System.out.println("ingrese apellidos");
        alumno.setApellidos(leer.nextLine());
        System.out.println("ingrese edad");
        alumno.setEdad(leer.nextInt());
        System.out.println("ingrese la carrera");
        alumno.setCarrera(leer.nextLine());
    return alumno;
    }
    
}
