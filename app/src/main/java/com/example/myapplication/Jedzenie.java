package com.example.myapplication;

public class Jedzenie {

    String nazwa;
    int cena;
    String kategoria;
    boolean czyPromocja;

    public Jedzenie(String nazwa, int cena, String kategoria, boolean czyPromocja) {
        this.nazwa = nazwa;
        this.cena = cena;
        this.kategoria = kategoria;
        this.czyPromocja = czyPromocja;
    }

    public Jedzenie(String nazwa, int cena, String kategoria) {
        this.nazwa = nazwa;
        this.cena = cena;
        this.kategoria = kategoria;
        this.czyPromocja = true;
    }

    @Override
    public String toString() {
        return "Jedzenie{" +
                "nazwa='" + nazwa + '\'' +
                ", cena=" + cena +
                ", kategoria='" + kategoria + '\'' +
                ", czyPromocja=" + czyPromocja +
                '}';
    }
}
