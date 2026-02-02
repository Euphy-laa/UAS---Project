package com.mycompany.topupgame;

// Konsep OOP: Class sederhana
public class Game {
    private final String namaGame;
    private final double harga;

    public Game(String namaGame, double harga) {
        this.namaGame = namaGame;
        this.harga = harga;
    }

    public String getNamaGame() { return namaGame; }
    public double getHarga() { return harga; }

    public void infoGame() {
        System.out.println("Game : " + namaGame);
        System.out.println("Harga Top-Up : $" + harga);
    }
}
