/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p11;
 import java.sql.*;
/**
 *
 * @author LENOVO
 */
public class KoneksiMysql {
    String url, usr, pwd, dbn;
    
    public KoneksiMysql (String dbn) {
            this.url = "jdbc:mysql://localhost/" + dbn;
            this.usr = "root";
            this.pwd = "";
        }
    public KoneksiMysql (String host, String user, String pass,String dbn) {
        this.url = "jdbc:mysql://" + host + "/" + dbn;
        this.usr = user;
        this.pwd = pass;
     }
   public Connection getConnection() {
       Connection con = null;
    try {
        Class.forName("com.mysql.jdbc.Driver");
        con = DriverManager.getConnection(this.url, this.usr,this.pwd);
    } catch (ClassNotFoundException e) {
        System.out.println ("Error #1 : " + e.getMessage());
            System.exit(0);
    } catch (SQLException e) {
        System.out.println ("Error #2 : " + e.getMessage());
    System.exit(0);
        }
    return con;
}

public static void main (String args[]) {
    try {KoneksiMysql kon = new KoneksiMysql ("penjualan");
    Connection c = kon.getConnection();
    System.out.println("Koneksi sukses...");
    }
    catch(Exception e){
        System.out.println("Error: "+e);
        }
    }
}
