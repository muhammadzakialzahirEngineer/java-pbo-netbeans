/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p10;

/**
 *
 * @author LENOVO
 */
public class MebelDemo {
    public static void main(String[] args) {
       AlmariMakan am = new AlmariMakan();
       am.harga=2500000;
       am.bahan="Jati";
       am.roda = true;
       if(am.roda==true){
           am.jmlRoda=4;
       }else{
       am.jmlRoda=0;
       }
        System.out.println("Harga    :"+am.harga);
        System.out.println("Bahan    :"+am.bahan);
        System.out.println("Roda     :"+am.roda);
        System.out.println("Jml Roda    :"+am.jmlRoda);
        am.discount(am.harga);
        System.out.println("Bayar    : "+(am.harga-am.diskon));
        System.out.println("---------------");
        
        AlmariPakaian ap = new AlmariPakaian();
        ap.harga=3000000;
        ap.bahan="Stainless";
        ap.jmlPintu=3;
        System.out.println("Harga    :"+ap.harga);
        System.out.println("Bahan    :"+ap.bahan);
        System.out.println("Jml Roda    :"+ap.jmlPintu);
        am.discount(ap.harga);
        System.out.println("Bayar    : "+(ap.harga-ap.diskon));
        System.out.println("---------------");
        
        MejaTamu mt = new MejaTamu();
        mt.harga=4500000;
        mt.bahan="Mahoni";
        mt.bentukKaca="Oval";
        mt.jmlkaki=1;
        System.out.println("Harga    :"+mt.harga);
        System.out.println("Bahan    :"+mt.bahan);
        System.out.println("Jml Roda    :"+mt.bentukKaca);
        System.out.println("Kaki     :"+mt.jmlkaki);
        am.discount(mt.harga);
        System.out.println("Bayar    : "+(mt.harga-mt.diskon));
        System.out.println("---------------");
    }
}
