/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p8;

/**
 *
 * @author LENOVO
 */

import java.util.Scanner;

public class TestHewan{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Hewan[] daftarHewan = {
            new Singa(),
            new Elang(),
            new Lebah(),
            new Paus()
        };

    String[] namaHewan = {"Singa", "Elang" , "Lebah" , "Paus"};

    boolean jalan = true;

    while(jalan){
        System.out.println("\n=======================================");
        System.out.println("        MENU PILIHAN HEWAN");
        System.out.println("=========================================");
        for (int i = 0 ; i < namaHewan.length ; i++){
            System.out.println((i + 1) + " . "+ namaHewan[i]);
        }
        System.out.println("5. Keluar");
        System.out.println("=========================================");
        System.out.println("Pilih hewan (1-5) : ");

        int pilihan = sc.nextInt();

        if (pilihan == 5){
            System.out.println("Terima kasih! Program selesai.");
            jalan = false;
        } else if (pilihan >= 1 && pilihan <= 4) {
            Hewan h = daftarHewan[pilihan - 1];

            System.out.println("\n-- Informasi " + namaHewan[pilihan - 1] + "---");

            System.out.println("Jenis : " +h.getJenis());
            System.out.println("Ciri : " +h.getCiri());
            h.suara();
            h.berjalan();
            h.bernafas();
        } else {
            System.out.println("Pilihan tidak valid! Silakan pilih 1-5.");
        }
    }

    sc.close();
    }
}
