/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p13;

import java.text.DecimalFormat;
/**
 *
 * @author LENOVO
 */

public class CustomFormat {

    public String customFormat(
        String pattern,
        double value
    ) {

        DecimalFormat df =
        new DecimalFormat(pattern);

        return df.format(value);
    }
}