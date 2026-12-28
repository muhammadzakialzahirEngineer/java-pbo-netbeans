/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p10;

/**
 *
 * @author LENOVO
 */
public class AlmariPakaian extends Almari implements Discountable {
    int jmlPintu;
    float diskon;
    public void discount(int harga){
    diskon = 0.15f * harga;
        System.out.println("Diskon  : "+diskon);
    }
}
