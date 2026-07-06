/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quiz;

/**
 *
 * @author Lenovo
 */
public class Kue {
    // Atribut privat untuk enkapsulasi
    private String idKue;
    private String namaKue;
    private double hargaJual;
    private int jumlahTersedia;
    private String kategori;

    // Constructor
    public Kue(String idKue, String namaKue, double hargaJual, int jumlahTersedia, String kategori) {
        this.idKue = idKue;
        this.namaKue = namaKue;
        this.hargaJual = hargaJual;
        this.jumlahTersedia = jumlahTersedia;
        this.kategori = kategori;
    }

    // Getter dan Setter (Enkapsulasi)
    public String getIdKue() { 
        return idKue; 
    }
    public void setIdKue(String idKue) { 
        this.idKue = idKue; 
    }

    public String getNamaKue() { 
        return namaKue; 
    }
    public void setNamaKue(String namaKue) { 
        this.namaKue = namaKue; 
    }

    public double getHargaJual() { 
        return hargaJual; 
    }
    public void setHargaJual(double hargaJual) { 
        this.hargaJual = hargaJual; 
    }

    public int getJumlahTersedia() {
        return jumlahTersedia; 
    }
    public void setJumlahTersedia(int jumlahTersedia) {
        this.jumlahTersedia = jumlahTersedia; 
    }

    public String getKategori() {
        return kategori; 
    }
    public void setKategori(String kategori) { 
        this.kategori = kategori; 
    }

    public double hitungTotalNilaiPenjualan() {
        return this.jumlahTersedia * this.hargaJual;
    }

   
    public void tampilkanInformasi() {
        System.out.println("========================================");
        System.out.println("ID Kue          : " + idKue);
        System.out.println("Nama Kue        : " + namaKue);
        System.out.println("Kategori        : " + kategori);
        System.out.println("Harga Jual      : Rp " + hargaJual);
        System.out.println("Stok Tersedia   : " + jumlahTersedia + " pcs");
        System.out.println("Total Aset Stok : Rp " + hitungTotalNilaiPenjualan());
        System.out.println("========================================");
    }
}
