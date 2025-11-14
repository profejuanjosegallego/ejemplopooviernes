package org.example.moldes;

public class Personaje {

    //ATRIBUTOS (VARIABLES)
    private String nombre;
    String colorOjos;
    String colorPelo;
    Integer fuerza;
    Integer inteligencia;

    public Personaje() {
    }

    public Personaje(String nombre, String colorOjos, String colorPelo, Integer fuerza, Integer inteligencia) {
        this.nombre = nombre;
        this.colorOjos = colorOjos;
        this.colorPelo = colorPelo;
        this.fuerza = fuerza;
        this.inteligencia = inteligencia;
    }

    @Override
    public String toString() {
        return "Personaje{" +
                "nombre='" + nombre + '\'' +
                ", colorOjos='" + colorOjos + '\'' +
                ", colorPelo='" + colorPelo + '\'' +
                ", fuerza=" + fuerza +
                ", inteligencia=" + inteligencia +
                '}';
    }

    //METODOS (FUNCIONES)
    public void saludar(){
        System.out.println("Hola soy "+this.nombre);
    }

}
