/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Quiz;

/**
 *
 * @author Lenovo
 */
public class MainKue {
    public static void main(String[] args) {
        // Membuat objek kue baru
        Kue kue1 = new Kue("K01", "Putri Salju", 75000, 20, "Kue Kering");
        Kue kue2 = new Kue("K02", "Bolu", 100000, 10, "Kue Basah");

        // Menampilkan informasi semua kue
        System.out.println("Daftar Kue Ibu:");
        kue1.tampilkanInformasi();
        kue2.tampilkanInformasi();
    }
}