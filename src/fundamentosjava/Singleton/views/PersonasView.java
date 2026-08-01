/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fundamentosjava.Singleton.views;

import fundamentosjava.Singleton.models.Alumno;
import fundamentosjava.Singleton.utils.ScannerSingleton;
import java.util.Scanner;

/**
 *
 * @author carlo
 */
public class PersonasView {
    private Scanner leer ;
    private Alumno alumno = new Alumno();
    
    public PersonasView(){
        this.leer = ScannerSingleton.getInstance().getScanner();
    }
    
    public Alumno crearAlumno(){
        
        System.out.println("Ingrese los datos solicitados");
        System.out.println("Ingrese nombres");
        alumno.setNombres(leer.next());
        System.out.println("ingrese apellidos");
        alumno.setApellidos(leer.next());
        System.out.println("ingrese edad");
        alumno.setEdad(leer.nextInt());
        System.out.println("ingrese la carrera");
        alumno.setCarrera(leer.next());
    return alumno;
    }
    
}
