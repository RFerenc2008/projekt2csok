package com.example.fuss;

public class Jatekos {
    String nev;
    String nemzetiseg;
    String pozicio;
    int gol;

    public Jatekos(String nev, String nemzetiseg, String pozicio, int gol) {
        this.nev = nev;
        this.nemzetiseg = nemzetiseg;
        this.pozicio = pozicio;
        this.gol = gol;
    }

    @Override
    public String toString() {
        return String.format("%s, %s, %s, %d gól",this.nev,this.nemzetiseg,this.pozicio,this.gol);
    }
}
