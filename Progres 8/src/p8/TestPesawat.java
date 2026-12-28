/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p8;

/**
 *
 * @author LENOVO
 */
public class TestPesawat{
    public static void main(String[] args) {
        Pesawat p = new Pesawat();
        PesawatTempur pt = new PesawatTempur();

        p.terbang();
        p.mendarat();

        System.out.println("....f16....");
        pt.terbang();
        pt.mendarat();
        pt.manuver();
    }   
}
