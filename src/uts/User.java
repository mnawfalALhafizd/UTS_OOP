/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts;

/**
 *
 * @author ASUS
 */
public class User { //membuat class user
    int id;      // Variabel untuk menyimpan ID user
    String email; // Variabel untuk email user
    String password; // Variabel untuk password user

    public void index() { // Method untuk menampilkan semua data
        System.out.println("SELECT * FROM user;"); // Simulasi query SELECT
    }

    public void store() { // Method untuk menyimpan data baru
        System.out.println("INSERT INTO user (id, email, password) VALUES (" 
            + id + ", '" + email + "', '" + password + "');"); // Query INSERT
    }

    public void update() {  // Method untuk update data
        System.out.println("UPDATE user SET email='" + email + 
            "', password='" + password + "' WHERE id=" + id + ";");  // Query UPDATE
    }

    public void destroy() { // Method untuk menghapus data
        System.out.println("DELETE FROM user WHERE id=" + id + ";"); // Query DELETE
    }
    
}
