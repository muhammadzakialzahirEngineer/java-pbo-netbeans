/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p10;

/**
 *
 * @author LENOVO
 */
abstract class Telepon {
    protected long nomer;
    public void telpon()
    {
    System.out.println("Sedang Menelepon " +nomer);
    }
}

class Handphone extends Telepon implements Kamera, Radio {
    private String gelombang;
    private float pixel;
    public void ambilGambar()
   {
    System.out.println("Gambar terambil..."+pixel);
   }
    public void setGelombang(String gel)
   {
    this.gelombang=gel;
       System.out.println("Dengar Radio..."+gel);
   }
    public void setPixel(float pixel)
   {
    this.pixel=pixel;
   }
    public void setNomor(long no)
   {
    this.nomer=no;
   }
}
