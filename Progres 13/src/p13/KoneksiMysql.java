/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p13;

/**
 *
 * @author LENOVO
 */
import java.sql.Connection;
import java.sql.DriverManager;

public class KoneksiMysql {

    private Connection con;

    public KoneksiMysql(
        String host,
        String user,
        String pass,
        String db
    ) throws Exception {

        Class.forName("com.mysql.jdbc.Driver");

        String url =
        "jdbc:mysql://" +
        host +
        ":3306/" +
        db;

        con =
        DriverManager.getConnection(
            url,
            user,
            pass
        );
    }

    public Connection getConnection() {
        return con;
    }
}
