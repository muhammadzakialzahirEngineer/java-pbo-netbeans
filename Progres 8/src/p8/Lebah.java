/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p8;

/**
 *
 * @author LENOVO
 */
public class Lebah extends Hewan{
    public Lebah(){
        super("Serangga", "Memiliki 6 kaki , bersayap , menghasilkan madu");
    }

    public void suara(){
        System.out.println("Lebah bersuara : BZZZZZ!!!");
    }

    public void berjalan(){
        System.out.println("Lebah bergerak dengan cara terbang mengguanakan sayap kecil");
    }

    public void bernafas(){
        System.out.println("Lebah bernafas menggunakan trakea (pembulah udara)");
    }
}