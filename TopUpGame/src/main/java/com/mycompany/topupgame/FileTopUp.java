package com.mycompany.topupgame;

import java.io.*;

// Konsep OOP: File Handling
public class FileTopUp {
    private static final String FILE_NAME = "topup.txt";

    public static void simpan(TopUp t) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(t.toFile());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data Top-Up!");
        }
    }

    public static void baca() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String data;
            while ((data = br.readLine()) != null) {
                String[] d = data.split(",");
                System.out.println(d[0] + " | " + d[1] + " | " + d[2] + 
                        " | Jumlah: " + d[3] + " | Status: " + d[4]);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file Top-Up!");
        }
    }
}
