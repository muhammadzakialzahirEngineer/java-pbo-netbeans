/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p10;

/**
 *
 * @author LENOVO
 */
public class Bangun2DDemo {
    public static void main(String[]args)
{
    BujurSangkar bs=new BujurSangkar(5);
    bs.cetakKeliling();
    bs.cetakLuas();
    System.out.println("-----------------------");
    
    PersegiPanjang pp = new PersegiPanjang(10, 5);
    pp.namaBidang("--PERSEGI PANJANG--");
    pp.cetakLuas();
    pp.cetakKeliling();
    System.out.println("-----------------------");
    
    Segitiga sg = new Segitiga(10, 13, 6, 7, 8);
    sg.namaBidang("--SEGITIGA--");
    sg.cetakLuas();
    sg.cetakKeliling();
    }
}
