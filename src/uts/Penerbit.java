/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts;

/**
 *
 * @author ASUS
 */
public class Penerbit {  int id; // Class Penerbit dan ID
    String namaPenerbit;  // Nama penerbit
    String alamatPenerbit; // Alamat Penerbit

    public void index() {
        System.out.println("SELECT * FROM penerbit;");
    }

    public void store() {
        System.out.println("INSERT INTO penerbit VALUES (" 
            + id + ", '" + namaPenerbit + "', '" + alamatPenerbit + "');");
    }

    public void update() {
        System.out.println("UPDATE penerbit SET namaPenerbit='" + namaPenerbit + 
            "', alamatPenerbit='" + alamatPenerbit + "' WHERE id=" + id + ";");
    }

    public void destroy() {
        System.out.println("DELETE FROM penerbit WHERE id=" + id + ";");
    }
    
}
