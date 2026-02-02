package com.mycompany.topupgame;

import java.util.Scanner;

public class TopUpGame {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        TopUp[] listTopUp = new TopUp[100];
        int jumlahTopUp = 0;

        Game ml = new Game("Mobile Legends", 10000);
        Game roblox = new Game("Roblox", 5000);
        Game genshin = new Game("Genshin Impact", 20000);

        TopUp t1 = new TopUpDiamond("Andi", "andi@gmail.com", ml, 50);
        t1.isDefault = true;
        listTopUp[jumlahTopUp++] = t1;

        TopUp t2 = new TopUpDiamond("Budi", "budi@gmail.com", roblox, 30);
        t2.isDefault = true;
        listTopUp[jumlahTopUp++] = t2;

        TopUp t3 = new TopUpDiamond("Caca", "caca@gmail.com", genshin, 100);
        t3.isDefault = true;
        listTopUp[jumlahTopUp++] = t3;

        SuperAdmin admin1 = new SuperAdmin();

        int pilihan;
        do {
            System.out.println("\n=== MENU TOP-UP GAME ONLINE ===");
            System.out.println("1. Tambah Data Top-Up");
            System.out.println("2. Ubah Data Top-Up");
            System.out.println("3. Cari Data Top-Up");
            System.out.println("4. Cek Status Top-Up");
            System.out.println("5. Tampilkan Semua Top-Up");
            System.out.println("6. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1 -> {
                    System.out.print("Nama User: ");
                    String nama = input.nextLine();
                    System.out.print("Email User: ");
                    String email = input.nextLine();
                    System.out.print("Nama Game: ");
                    String namaGame = input.nextLine();
                    System.out.print("Jumlah Diamond: ");
                    int jumlah = input.nextInt();
                    input.nextLine();

                    Game game = new Game(namaGame, jumlah * 100);
                    TopUp t = new TopUpDiamond(nama, email, game, jumlah);
                    listTopUp[jumlahTopUp++] = t;
                    t.prosesTopUp();
                    FileTopUp.simpan(t);
                }
                case 2 -> {
                    System.out.print("Nama User untuk diubah: ");
                    String cari = input.nextLine();
                    boolean ketemu = false;
                    for (int i = 0; i < jumlahTopUp; i++) {
                        if (listTopUp[i].getNama().equalsIgnoreCase(cari)) {
                            System.out.print("Nama Baru: ");
                            String n = input.nextLine();
                            if (!n.isEmpty()) listTopUp[i].setNama(n);

                            System.out.print("Jumlah Diamond Baru: ");
                            int jml = input.nextInt();
                            input.nextLine();
                            if (jml > 0) listTopUp[i].setJumlah(jml); // gunakan setter

                            System.out.println("Data berhasil diubah!");
                            ketemu = true;
                            break;
                        }
                    }
                    if (!ketemu) System.out.println("User tidak ditemukan!");
                }
                case 3 -> {
                    System.out.print("Nama User untuk dicari: ");
                    String cari = input.nextLine();
                    boolean ketemu = false;
                    for (int i = 0; i < jumlahTopUp; i++) {
                        if (listTopUp[i].getNama().equalsIgnoreCase(cari)) {
                            listTopUp[i].infoTopUp();
                            ketemu = true;
                            break;
                        }
                    }
                    if (!ketemu) System.out.println("Data tidak ditemukan!");
                }
                case 4 -> {
                    System.out.print("Nama User untuk cek status: ");
                    String cari = input.nextLine();
                    boolean ketemu = false;
                    for (int i = 0; i < jumlahTopUp; i++) {
                        if (listTopUp[i].getNama().equalsIgnoreCase(cari)) {
                            System.out.println("Status Top-Up: " + listTopUp[i].status);
                            ketemu = true;
                            break;
                        }
                    }
                    if (!ketemu) System.out.println("Data tidak ditemukan!");
                }
                case 5 -> {
                    System.out.println("\n=== Semua Top-Up ===");
                    for (int i = 0; i < jumlahTopUp; i++) {
                        listTopUp[i].infoTopUp();
                    }
                }
                case 6 -> System.out.println("Keluar dari program...");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 6);
    }
}
