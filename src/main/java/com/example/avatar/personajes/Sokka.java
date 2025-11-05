package com.example.avatar.personajes;

public class Sokka extends Personaje {
    private boolean boomerang;
    public Sokka() {
        super("Sokka", "Tribu Agua");
        this.boomerang = true;
    }

    public boolean isBoomerang() {
        return boomerang;
    }


}
