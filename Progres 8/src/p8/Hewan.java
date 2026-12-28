/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p8;

/**
 *
 * @author LENOVO
 */
public class Hewan {
    protected String jenis;
    protected String ciri;

    public Hewan(String jenis, String ciri) {
        this.jenis = jenis;
        this.ciri = ciri;
    }

    public void suara(){
        System.out.println("Suara Hewan");
    }

    public void berjalan(){
        System.out.println("Hewan berjalan");
    }

    public void bernafas(){
        System.out.println("Cara Bernafas: -");
    }

    public String getJenis(){
        return jenis;
    }

    public String getCiri(){
        return ciri;
    }
}
