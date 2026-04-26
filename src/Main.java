/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class Main {
    public static void main(String[] args) {
        // Object dari constructor tanpa parameter
        Caffe caffe1 = new Caffe();
        caffe1.infoCaffe();
        caffe1.bukaCaffe();

        System.out.println();

        // Object dari constructor dengan parameter
        Caffe caffe2 = new Caffe("Kopi Nusantara", "Banjarmasin", 15);
        caffe2.infoCaffe();
        caffe2.bukaCaffe();

        // Contoh penggunaan method dengan nilai balik
        System.out.println("Jumlah meja di " + caffe2.getJumlahMeja());
    }
}
