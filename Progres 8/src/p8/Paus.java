/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p8;

/**
 *
 * @author LENOVO
 */
public class Paus extends Hewan{
    public Paus(){
        super("Mamalia", "Hewan terbesar dilautan , bernafas ke permukaan air");
    }

    public void suara(){
        System.out.println("Paus bersuara : WUUUUMMMM... (gelombang suara bawah laut)");
    }

    public void berjalan(){
        System.out.println("Paus bergerak dengan cara berenang menggunakan sirip");
    }

    public void bernafas(){
        System.out.println("Paus bernafas menggunakan paru-paru (melalui lubang di kepala)");
    }
}