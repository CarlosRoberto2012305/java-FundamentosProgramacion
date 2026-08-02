package fundamentosjava.SingletonEjercicio.system;

import fundamentosjava.SingletonEjercicio.utils.Operaciones;
import fundamentosjava.SingletonEjercicio.utils.ScannerSingleton;
import java.util.Scanner;

public class EjercicioSingleton {

    private static EjercicioSingleton instancia;
    private Scanner leer = ScannerSingleton.getInstance().getScanner();
    private Integer[] numeros = new Integer[100];
    private Integer cantidad;
    
    private EjercicioSingleton (){}
    
    public static EjercicioSingleton getInstance(){
        if (instancia == null){
            instancia = new EjercicioSingleton();
        }
        return instancia;
    }
    
    public void iniciar(){
        solicitarCantidad();
        Operaciones.llenarVector(numeros, cantidad, leer);
        mostrarMenu();
        leer.close();
    }
    
    private void solicitarCantidad(){
        System.out.println("cuantos numeros ingresara?");
        cantidad = leer.nextInt();
    }
    
    private void mostrarMenu() {
        int opcion = 0;

        while (opcion != 5) {

            System.out.println(" MENu DE OPCIONES ");
            System.out.println("1. Orden Ascendente");
            System.out.println("2. Orden Descendente");
            System.out.println("3. Numero Mayor");
            System.out.println("4. Numero Menor");
            System.out.println("5. Salir");

            opcion = leer.nextInt();

            switch (opcion) {

                case 1:
                    Operaciones.burbujaAsc(numeros, cantidad);
                    Operaciones.mostrarVector(numeros, cantidad);
                    break;

                case 2:
                    Operaciones.burbujaDesc(numeros, cantidad);
                    Operaciones.mostrarVector(numeros, cantidad);
                    break;

                case 3:
                    System.out.println("Numero mayor: "
                            + Operaciones.obtenerMayor(numeros, cantidad));
                    break;

                case 4:
                    System.out.println("Numero menor: "
                            + Operaciones.obtenerMenor(numeros, cantidad));
                    break;

                case 5:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción inválida.");

            }
        }   
    }
}
