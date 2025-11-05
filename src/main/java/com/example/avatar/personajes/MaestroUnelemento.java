package com.example.avatar.personajes;

public abstract class MaestroUnelemento extends Personaje{


    public MaestroUnelemento(String nombre, String tribu) {
        super(nombre, tribu);
    }

    public abstract void atacar();
}
