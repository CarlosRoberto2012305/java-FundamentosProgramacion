package fundamentosjava.Singleton.system;

import fundamentosjava.Singleton.models.Alumno;
import java.util.Scanner;

public class Singleton {
    public static void main (String[] args){
        Scanner leer = new Scanner(System.in);
        personasView  menu = new personasView();
        Integer op;
        
        System.out.println("Bienvenido al sistema");
        System.out.println("Seleccione la aopcion que deseas realizar");
        System.out.println("1. agregar alumno");
        op= leer.nextInt();
        
        switch(op){
            case 1:
                menu.crearAlumno();
                    }
    }
}
