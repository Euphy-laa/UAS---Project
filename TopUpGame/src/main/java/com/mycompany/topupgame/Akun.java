package com.mycompany.topupgame;

// Superclass untuk menyimpan data user
// Konsep OOP: Encapsulation + Superclass
public class Akun {
    protected String nama;
    protected String email;

    public Akun(String nama, String email) {
        this.nama = nama;
        this.email = email;
    }

    public Akun() {
        this.nama = "Belum Ditentukan";
        this.email = "belum@akun.com";
    }

    public void info() {
        System.out.println("=========================================");
        System.out.println("Nama  : " + nama);
        System.out.println("Email : " + email);
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
