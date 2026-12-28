/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p10;

/**
 *
 * @author LENOVO
 */
public class AlmariMakan extends Almari implements Discountable {
    int jmlRoda;
    float diskon;
    public void discount(int harga){
    diskon = 0.1f * harga;
        System.out.println("Diskon  : "+diskon);
    }
}
