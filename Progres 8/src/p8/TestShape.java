/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p8;

/**
 *
 * @author LENOVO
 */
public class TestShape {
    public static void main(String[] args) {
        
        System.out.println("==== Uji Class Shape ====");
        Shape s1 = new Shape();
        System.out.println(s1);
        Shape s2 = new Shape("blue" , false);
        System.out.println(s2);

        System.out.println("\n==== Uji Class Circle =====");
        Circle c1 = new Circle();
        System.out.println(c1);
        System.out.printf(" Area : %.2f%n", c1.getArea());
        System.out.printf(" Parameter : %.2f%n", c1.getPerimeter());

        Circle c2 = new Circle(5.0);
        System.out.println(c2);
        System.out.printf(" Area : %.2f%n", c2.getArea());
        System.out.printf(" Parameter : %.2f%n", c2.getPerimeter());

        Circle c3 = new Circle(3.0, "green", false);
        System.out.println(c3);
        System.out.printf(" Area : %.2f%n", c3.getArea());
        System.out.printf(" Parameter : %.2f%n", c3.getPerimeter());

        System.err.println("\n==== Ujo Class Rectangle ====");
        Rectangle r1 = new Rectangle();
        System.out.println(r1);
        System.out.printf(" Area : %.2f%n", r1.getArea());
        System.out.printf(" Parameter : %.2f%n", r1.getPerimeter());

        Rectangle r2 = new Rectangle(4.0 ,  7.0);
        System.out.println(r2);
        System.out.printf(" Area : %.2f%n", r2.getArea());
        System.out.printf(" Parameter : %.2f%n", r2.getPerimeter());

        Rectangle r3 = new Rectangle(3.0, 6.0, "yellow", true);
        System.out.println(r3);
        System.out.printf(" Area : %.2f%n", r3.getArea());
        System.out.printf(" Parameter : %.2f%n", r3.getPerimeter());

        System.err.println("\n==== Ujo Class Square ====");
        Square sq1 = new Square();
        System.out.println(sq1);
        System.out.printf(" Area : %.2f%n", sq1.getArea());
        System.out.printf(" Parameter : %.2f%n", sq1.getPerimeter());

        Square sq2 = new Square(5.0);
        System.out.println(sq2);
        System.out.printf(" Area : %.2f%n", sq2.getArea());
        System.out.printf(" Parameter : %.2f%n", sq2.getPerimeter());

        Square sq3 = new Square(8.0, "Purple", false);
        System.out.println(sq3);
        System.out.printf(" Area : %.2f%n", sq3.getArea());
        System.out.printf(" Parameter : %.2f%n", sq3.getPerimeter());
        
        System.out.println("\n==== Uji Setter?Getter ====");
        c2.setColor("orange");
        c2.setFilled(false);
        c2.setRadius(10.0);
        System.out.println("Circle after set: "+c2);

        sq2.setSide(12.0);
        System.out.println("Square after setSide(12): " +sq2);
        System.out.printf(" Side : %.2f%n" , sq2.getSide());
    }
}