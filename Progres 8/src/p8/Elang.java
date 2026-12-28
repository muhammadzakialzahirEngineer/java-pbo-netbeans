/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p8;

/**
 *
 * @author LENOVO
 */
public class Elang extends Hewan{
    public Elang(){
        super("Burung", "Memiliki sayap lebar , penglihatan tajam , paruh bengkok");
    }

    public void suara(){
        System.out.println("Elang bersuara : KKREEEKK!!!");
    }

    public void berjalan(){
        System.out.println("Elang bergerak dengan cara  terbang menggunakan sayap");
    }

    public void bernafas(){
        System.out.println("Elang bernafas menggunakan paru-paru");
    }
}