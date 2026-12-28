/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p8;

/**
 *
 * @author LENOVO
 */
public class MatematikaDemo{
    public static void main(String[] args) {
        Matematika mtk= new Matematika();
        mtk.pertambahan(20, 20);
        mtk.pengurangan(10, 5);
        mtk.perkalian(11, 77);
        mtk.pembagian(100, 15);

        Matematika mtkku= new Matematika();
        mtkku.pertambahan(12.5f, 28.7f, 14.2f);
        mtkku.pengurangan(77.7f, 27.5f , 12.5f);
        mtkku.perkalian(22.2f, 99.9f, 14.6f);
        mtkku.pembagian(100f, 6f , 4.3f);
    }
}
