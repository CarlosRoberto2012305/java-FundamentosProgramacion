package fundamentosjava.SingletonEjercicio.utils;

import java.util.Scanner;


public class Operaciones {
  
   public static void burbujaAsc(Integer[] v, Integer num) {

        for (int i = 0; i < num - 1; i++) {

            for (int j = 0; j < num - 1; j++) {

                if (v[j] > v[j + 1]) {

                    int temp = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = temp;

                }

            }

        }

    }

    public static void burbujaDesc(Integer[] v, Integer num) {

        for (int i = 0; i < num - 1; i++) {

            for (int j = 0; j < num - 1; j++) {

                if (v[j] < v[j + 1]) {

                    int temp = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = temp;

                }

            }

        }

    }

    public static Integer obtenerMayor(Integer[] v, Integer num) {

        Integer mayor = v[0];

        for (int i = 1; i < num; i++) {

            if (v[i] > mayor) {
                mayor = v[i];
            }

        }

        return mayor;

    }

    public static Integer obtenerMenor(Integer[] v, Integer num) {

        Integer menor = v[0];

        for (int i = 1; i < num; i++) {

            if (v[i] < menor) {
                menor = v[i];
            }

        }

        return menor;

    }

    public static void llenarVector(Integer[] v, Integer num, Scanner leer) {

        for (int i = 0; i < num; i++) {

            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            v[i] = leer.nextInt();

        }

    }

    public static void mostrarVector(Integer[] v, Integer num) {

        System.out.println();

        for (int i = 0; i < num; i++) {

            System.out.println(v[i]);

        }

    }

}