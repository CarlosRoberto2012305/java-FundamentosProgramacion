/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fundamentosjava.Singleton.models;

/**
 *
 * @author carlo
 */
public class Alumno extends Persona {

    /*extende es el que inicia la herencia*/
    private String carrera;

    public Alumno() {
        super();
    }

    public Alumno(String nombres, String apellidos, Integer edad, String carrera) {
        super(nombres, apellidos, edad);
        this.carrera = carrera;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    @Override
    /*para que no se imprima el espacio de memoria (hash)y se comporte de otra manera*/
    public String toString() {
        return super.toString() + " Carrera: " + carrera;
    }
    
    public String obtenerCarrera(){
        return "alumno de la carrera" + carrera;
    }

}
