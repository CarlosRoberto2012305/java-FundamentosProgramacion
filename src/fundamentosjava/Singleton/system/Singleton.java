package fundamentosjava.Singleton.system;

import fundamentosjava.Singleton.utils.ScannerSingleton;
import fundamentosjava.Singleton.views.PersonasView;
import java.util.Scanner;

public class Singleton {

    public static void main(String[] args) {
        Scanner leer = ScannerSingleton.getInstance().getScanner();
        PersonasView menu = new PersonasView();
        Integer op;

        System.out.println("Bienvenido al sistema");
        System.out.println("Seleccione la aopcion que deseas realizar");
        System.out.println("1. agregar alumno");
        op = leer.nextInt();

        switch (op) {
            case 1 -> menu.crearAlumno();
            default -> System.out.println("Ingrese la opcion correcta");
        }
    }
}
