/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class Caffe {
    private String nama;
    private String lokasi;
    private int jumlahMeja;

    public Caffe() {
        this.nama = "Default Caffe";
        this.lokasi = "Belum ditentukan";
        this.jumlahMeja = 0;
    }

    public Caffe(String nama, String lokasi, int jumlahMeja) {
        this.nama = nama;
        this.lokasi = lokasi;
        this.jumlahMeja = jumlahMeja;
    }

    public void bukaCaffe() {
        System.out.println(nama + " di " + lokasi + " sekarang buka!");
    }

    public int getJumlahMeja() {
        return jumlahMeja;
    }

    public void infoCaffe() {
        System.out.println("Nama: " + nama);
        System.out.println("Lokasi: " + lokasi);
        System.out.println("Jumlah Meja: " + jumlahMeja);
    }
}


