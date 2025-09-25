/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package KaliBagi2;
import java.util.Scanner;
/**
 *
 * @author musti
 */
public class KaliBagi2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int x = input.nextInt();

        int hasilKali = x << 1; 
        int hasilBagi = x >> 1; 

        System.out.println("=== Hasil Operasi Tanpa Operator Matematika ===");
        System.out.println("Nilai awal: " + x);
        System.out.println("Perkalian dengan 2 (x << 1): " + hasilKali);
        System.out.println("Pembagian dengan 2 (x >> 1): " + hasilBagi);
    }
}
