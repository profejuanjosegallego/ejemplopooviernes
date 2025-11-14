package org.example;


import org.example.moldes.Personaje;

public class Main {
    public static void main(String[] args) {

        //Como se crea un objeto?

        //1. Recorda que el objeto
        //es un elemento que sale de una clase

        //2. en los libros a los objetos los llaman
        //instancias de la clase(hijo de una clase)

        //3. los objetos tecnicamente son variables

        Integer edad = 36;

        Personaje objeto=new Personaje();
        Personaje objetoDos=new Personaje("Goku","negros","negro",-100,40);

        System.out.println(objeto);
        System.out.println(objetoDos);


    }
}