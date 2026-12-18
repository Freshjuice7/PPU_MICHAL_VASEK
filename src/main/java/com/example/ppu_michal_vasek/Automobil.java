package com.example.ppu_michal_vasek;

public class Automobil {
    private final String spz;
    private final String myciProgram;
    private final boolean voskovani;
    private final double cena;

    Automobil(String spz, String myciProgram, boolean voskovani) {
        this.spz = spz;
        this.myciProgram = myciProgram;
        this.voskovani = voskovani;

        double vypoctenaCena = 0.0;
        switch (myciProgram) {
            case "Základní" -> vypoctenaCena += 100;
            case "Standard" -> vypoctenaCena += 200;
            case "Premium" -> vypoctenaCena += 300;
            default -> throw new IllegalArgumentException("Neznámý mycí program: " + myciProgram);
        }
        if (voskovani) {
            vypoctenaCena += 50;
        }
        this.cena = vypoctenaCena;
    }

    public String getSpz() {
        return spz;
    }

    public String getMyciProgram() {
        return myciProgram;
    }

    public boolean isVoskovani() {
        return voskovani;
    }

    public double getCena() {
        return cena;
    }

    @Override
    public String toString() {
        return "Spz: " + spz + " |  Mycí program: " + myciProgram + " |  voskování: " + voskovani + " |  cena: " + cena;
    }
}