/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p10;

/**
 *
 * @author LENOVO
 */
public class Segitiga extends Bangun2D {
    private int a, t , s1 , s2 , s3;
    private String x;
    
    public Segitiga(int a , int t, int s1 , int s2 ,int s3){
        this.a = a ;
        this.t = t ;
        this.s1 = s1 ;
        this.s2 = s2 ;
        this.s3 = s3 ;
        System.out.println("Alas Segitiga\t :  "+a);
        System.out.println("Tinggi Segitiga\t : "+t);
        System.out.println("Sisi Pertama Segitiga\t : "+s1);
        System.out.println("Sisi Kedua Segitiga\t : "+s2);
        System.out.println("Sisi Ketiga Segitiga\t : "+s3);
    }
    
    public void cetakLuas(){
        int luas=   (a * t) / 2;
        System.out.println("Luas\t: "+luas);
    }
    
    public void cetakKeliling(){
        int keliling = s1 * s2 * s3;
        System.out.println("Keliling\t: "+keliling);
    }
    
    public void namaBidang(String x){
        this.x = x;
        System.out.println(x);
    }
}
