/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fundamentosjava.Singleton.models;

/**
 *
 * @author carlo
 */
public abstract class Persona {

    /*abstract no permite crear un objeto generico*/
    private String nombres;
    private String apellidos;
    private Integer edad;

    public Persona() {
    }

    public Persona(String nombres, String apellidos, Integer edad) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.edad = edad;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    @Override
    /*de bash a texto legible*/
    public String toString() {
        return "Nombres: " + nombres + " Apellidos: " + apellidos + " Edad: " + edad;
    }
}
