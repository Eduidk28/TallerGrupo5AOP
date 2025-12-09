/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package talleraop.Singleton;

/**
 *
 * @author Steven Noriega
 */
public class Chef {
    private static Chef Chefprincipal;
    private String nombre;
    private int experiencia;
    
    private Chef(){
        nombre = "Gordon Ramsey";
        experiencia = 25;

    }

    public static Chef getInstance() {
        if ( Chefprincipal == null) {
            Chefprincipal = new Chef();
        }
        return Chefprincipal;
    }

    
    public String getNombre() {
        return nombre;
    }

    public int getExperiencia() {
        return experiencia;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }


    public void cocinar(){
        System.out.println("El Chef" + " "+nombre + " esta cocinando un platillo especial.");
    }

    public int calificarIngredientes(String ingredientes) {
        System.out.println("El Chef esta evaluando los ingredientes: " + ingredientes);
        int calificacion = (int) (Math.random() * 10 + 1); 
        return calificacion;
    }

    @Override
    public String toString() {
        return "chef" + " "+ nombre + " " + "con " + experiencia + " anios de experiencia";
    }


}
