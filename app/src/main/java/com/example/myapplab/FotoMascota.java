package com.example.myapplab;

public class FotoMascota {
    private final int imagen;
    private final int likes;

    public FotoMascota(int imagen, int likes) {
        this.imagen = imagen;
        this.likes = likes;
    }

    public int getImagen() {
        return imagen;
    }

    public int getLikes() {
        return likes;
    }
}


