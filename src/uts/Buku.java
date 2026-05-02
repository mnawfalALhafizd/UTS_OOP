/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts;

/**
 *
 * @author ASUS
 */
public class Buku {int id;  // Class Buku
    String judul;    // Judul buku
    String penulis;  // Nama penulis 
    int tahun;       // Tahun penulis
    Penerbit penerbit; // Relasi class ke penulis

    public void index() { // Menampilkan data buku
        System.out.println("SELECT * FROM buku;");
    }

    public void store() {  // Menyimpan data buku
        System.out.println("INSERT INTO buku VALUES (" 
            + id + ", '" + judul + "', '" + penulis + "', " + tahun + ", " + penerbit.id + ");");
    }

    public void update() { // Update data buku
        System.out.println("UPDATE buku SET judul='" + judul + 
            "', penulis='" + penulis + "', tahun=" + tahun + 
            ", penerbit_id=" + penerbit.id + " WHERE id=" + id + ";");
    }

    public void destroy() { // Menghapus data buku
        System.out.println("DELETE FROM buku WHERE id=" + id + ";");
    }
    
}
