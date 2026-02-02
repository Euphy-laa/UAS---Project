package com.mycompany.topupgame;

// Konsep OOP: Polymorphism, Abstraction
public class TopUpDiamond extends TopUp {

    public TopUpDiamond(String nama, String email, Game game, int jumlah) {
        super(nama, email, game, jumlah);
    }

    @Override
    public void prosesTopUp() {
        if (jumlah > 0) {
            status = StatusTopUp.BERHASIL;
            System.out.println(nama + " berhasil top-up " + jumlah + " Diamond untuk " + game.getNamaGame());
        } else {
            status = StatusTopUp.GAGAL;
            System.out.println("Top-Up gagal, jumlah tidak valid!");
        }
    }
}
