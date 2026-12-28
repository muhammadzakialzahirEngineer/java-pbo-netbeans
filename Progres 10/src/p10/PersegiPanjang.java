/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p10;

/**
 *
 * @author LENOVO
 */
public class PersegiPanjang extends Bangun2D {
    private int p,l;
    private String x;
    
    public PersegiPanjang(int p , int l){
        this.p = p ;
        this.l = l ;
        System.out.println("Panjang Persegi Panjang\t :  "+p);
        System.out.println("Lebar Persegi Panjang\t : "+l);
    }
    
    public void cetakLuas(){
        int luas= p * l;
        System.out.println("Luas\t: "+luas);
    }
    
    public void cetakKeliling(){
        int keliling = 2 * (p+l);
        System.out.println("Keliling\t: "+keliling);
    }
    
    public void namaBidang(String x){
        this.x = x;
        System.out.println(x);
    }
}

