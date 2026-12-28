/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p8;

/**
 *
 * @author LENOVO
 */
public class TestPesawat2 {
    public static void main(String[] args) {
     PesawatTempur Pt = new PesawatTempur();
     
     Pt.sayap=4;Pt.ekor=2;
     Pt.terbang();
     Pt.manuver();
     Pt.mendarat();
     System.out.println("Sayap\t : "+Pt.sayap);
     System.out.println("Ekor\t : "+Pt.ekor);
    }
}
