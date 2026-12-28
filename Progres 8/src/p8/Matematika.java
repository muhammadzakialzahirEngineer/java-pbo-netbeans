/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p8;

/**
 *
 * @author LENOVO
 */
public class Matematika{
    int a , b , hasil ; float hasil1;
    void pertambahan(int a, int b){
        System.out.println("-------Menggunakan Integer-------");
        hasil=a+b;
        System.out.println("Pertambahan: "+a+" + "+b+" = "+hasil);
    }
    void pengurangan(int a, int b){
        hasil=a-b;
        System.out.println("Pengurangan: "+a+" - "+b+" = "+hasil);
    }
    void perkalian(int a, int b){
        hasil=a*b;
        System.out.println("Perkalian: "+a+" x "+b+" = "+hasil);
    }
    void pembagian(int a, int b){
        hasil=a/b;
        System.out.println("Pembagian: "+a+" / "+b+" = "+hasil);
    }
    
    //Menggunakan Float
    void pertambahan(float a, float b, float c){ //overloding
        System.out.println("-------Menggunakan Float-------");
        hasil1=a+b+c;
        System.out.println("Pertambahan: "+a+" + "+b+" + "+c+" = "+hasil1);
    }
    void pengurangan(float a, float b ,float c){
        hasil1=a-b-c;
        System.out.println("Pengurangan: "+a+" - "+b+" - "+c+" = "+hasil1);
    }
    void perkalian(float a, float b, float c){
        hasil1=a*b;
        System.out.println("Perkalian: "+a+" x "+b+" x "+c+" = "+hasil1);
    }
    void pembagian(float a, float b , float c){
        hasil1=a/b/c;
        System.out.println("Pembagian: "+a+" / "+b+" / "+c+" = "+hasil1);
    }

}