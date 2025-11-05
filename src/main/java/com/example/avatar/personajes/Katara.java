package com.example.avatar.personajes;

import com.example.avatar.interfaces.IMaestroAgua;

public class Katara extends MaestroUnelemento implements IMaestroAgua {

    private boolean collar;

    public Katara() {
        super("Katara", "Tribu Agua");
        this.collar = true;
    }

    public boolean isCollar() {
        return collar;
    }

    @Override
    public void atacar() {
        System.out.println("Katara ataca con agua!");
    }

    @Override
    public void controlarAgua() {
    System.out.println("Katara controlar agua!");
    }
}
