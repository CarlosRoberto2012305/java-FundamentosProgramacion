
package fundamentosjava.SingletonEjercicio;

import fundamentosjava.SingletonEjercicio.system.EjercicioSingleton;

/**
 *
 * @author carlo
 */
public class mainEjercicioSingleton {
    public static void main(String args[]){
    EjercicioSingleton ejercicio = EjercicioSingleton.getInstance();
    ejercicio.iniciar();
    }
    
}
