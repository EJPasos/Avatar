package com.example.avatar.personajes;

import com.example.avatar.interfaces.IMaestroAgua;
import com.example.avatar.interfaces.IMaestroAire;
import com.example.avatar.interfaces.IMaestroFuego;
import com.example.avatar.interfaces.IMaestroTierra;

public class Aang extends Personaje implements IMaestroAire, IMaestroAgua, IMaestroFuego, IMaestroTierra {
    private boolean EstadoAvatar;

    public Aang() {
        super("Aang", "Nómadas Aire");
        this.EstadoAvatar = false;
    }



    @Override
    public void controlarAgua() {
        if (EstadoAvatar) {
            System.out.println("Aang ataca con agua!");
        }
        else System.out.println("Aang controla el agua!");
    }

    @Override
    public void controlarAire() {
        if (EstadoAvatar) {
            System.out.println("Aang ataca con aire!");
        } else System.out.println("Aang controla el aire!");
    }

    @Override
    public void controlarFuego() {
    if (EstadoAvatar) {
        System.out.println("Aang ataca con fuego!");
    } else System.out.println("Aang controla el fuego!");
    }

    @Override
    public void controlarTierra() {
    if (EstadoAvatar) {
        System.out.println("Aang ataca con tierra!");
    } else System.out.println("Aang controla la tierra!");
    }

    public void setEstadoAvatar(boolean estadoAvatar) {
        EstadoAvatar = estadoAvatar;
    }
}
