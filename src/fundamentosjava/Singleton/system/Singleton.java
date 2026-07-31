/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fundamentosjava.Singleton.system;

import fundamentosjava.Singleton.models.Alumno;
import fundamentosjava.Singleton.models.Profesor;
import fundamentosjava.Singleton.interfaces.IActividad;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author carlo
 */
public class Singleton {
    public static void main (String[] args){
        Alumno alumno1 = new Alumno("tor","lam",7,"primaria");
        Alumno alumno2 = new Alumno("asd","ert",7,"Secundaria");
        Alumno alumno3 = new Alumno("tor","lam",7,"primaria");
        Profesor profesor1= new Profesor("lee","kan",30,"Informatica");
        
        
        List<IActividad> atividades = new ArrayList<>();
        atividades.add(alumno3);
        atividades.add(alumno1);
        atividades.add(alumno2);
        atividades.add(profesor1);
        
        System.out.println("polimorfismo como funcina interfaz actividad en los diferente objetos");
        
        for(IActividad actividad:atividades){
        actividad.realizarActividad();
        }
    }
}
