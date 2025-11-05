package com.example.avatar.personajes;

public class Personaje {
    protected String nombre;
    protected String nacion;
    protected String estadoDeAnimo;

    public Personaje(String nombre, String tribu) {
        this.nombre = nombre;
        this.nacion = tribu;
        this.estadoDeAnimo = "neutral";
    }


    public String getNombre() {
        return nombre;
    }


    public String getNacion() {
        return nacion;
    }

    public void Presentar() {
        System.out.println("Hola, mi nombre es " + nombre + " y pertenezco a la " + nacion + " y estoy " + estadoDeAnimo);
    }

    @Override
    public String toString() {
        return "Personaje{" +
                "nombre='" + nombre + '\'' +
                ", tribu='" + nacion + '\'' +
                '}';
    }
}
