/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fundamentosjava.Singleton.models;

/**
 *
 * @author carlo
 */
public class Profesor extends Persona {

    private String materia;

    public Profesor() {
        super();
    }

    public Profesor(String nombres, String apellidos, Integer edad, String materia) {
        super(nombres, apellidos, edad);
        this.materia = materia;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }
    
    @Override
    public String toString(){
    return super.toString() +" Materia: "+materia;
    }
}
