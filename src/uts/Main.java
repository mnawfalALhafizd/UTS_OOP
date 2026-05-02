/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts;

/**
 *
 * @author ASUS
 */
public class Main {  public static void main(String[] args) { // Class utama (program dijalankan dari sini)


        User user = new User();  // Membuat object user
        user.id = 1;    // Isi ID
        user.email = "user@gmail.com";  // Isi email
        user.password = "123";   // Isi password

        user.index();   // Menampilkan data
        user.store();   // Simpan data
        user.update();  // Update data
        user.destroy(); // Hapus data

        System.out.println("==========");  // Pembatas output


        Penerbit p = new Penerbit(); // Membuat object penerbit
        p.id = 1;
        p.namaPenerbit = "Gramedia";
        p.alamatPenerbit = "Jakarta";

        p.index();
        p.store();
        p.update();
        p.destroy();

        System.out.println("==========");

        Buku b = new Buku(); // Membuat object buku
        b.id = 1;
        b.judul = "Java Dasar";
        b.penulis = "Budi";
        b.tahun = 2024;
        b.penerbit = p;  // Menghubungkan buku dengan penerbit


        b.index();
        b.store();
        b.update();
        b.destroy();
    }
    
}
