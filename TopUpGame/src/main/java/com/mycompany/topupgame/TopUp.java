package com.mycompany.topupgame;

// Konsep OOP: Abstraction + Inheritance
public abstract class TopUp extends Akun {
    protected Game game;
    protected int jumlah;
    protected StatusTopUp status;
    boolean isDefault = false;

    public TopUp(String nama, String email, Game game, int jumlah) {
        super(nama, email);
        this.game = game;
        this.jumlah = jumlah;
        this.status = StatusTopUp.PENDING;
    }

    // Abstract method → Polymorphism
    abstract public void prosesTopUp();
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }

    public void infoTopUp() {
        super.info();
        System.out.println("Game   : " + game.getNamaGame());
        System.out.println("Jumlah : " + jumlah);
        System.out.println("Status : " + status);
        System.out.println("========================================\n");
    }

    public String toFile() {
        return nama + "," + email + "," + game.getNamaGame() + "," + jumlah + "," + status;
    }
}
