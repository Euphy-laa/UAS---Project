package com.mycompany.topupgame;

// Konsep OOP: Implementasi Interface + Abstraction + Inheritance
public class SuperAdmin extends Admin implements KelolaDataTopUp {

    @Override
    public void tampilMenu() {
        System.out.println("========================");
        System.out.println("1. Tambah Top-Up");
        System.out.println("2. Ubah Top-Up");
        System.out.println("3. Tambah User");
        System.out.println("4. Hapus User");
        System.out.println("========================");
    }

    @Override
    public void tambahData() {
        System.out.println("========================");
        System.out.print("Masukkan Data Top-Up : ");
    }

    @Override
    public void ubahData() {
        System.out.println("========================");
        System.out.print("Masukkan Data Top-Up yang akan diubah : ");
    }

    @Override
    public void tambahUser() {
        System.out.println("========================");
        System.out.print("Masukkan nama User : ");
    }

    @Override
    public void hapusUser() {
        System.out.println("========================");
        System.out.print("Masukkan nama User : ");
    }
}
