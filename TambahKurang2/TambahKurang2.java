/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TambahKurang2;

/**
 *
 * @author musti
 */
public class TambahKurang2 {
    public static void main(String[] args) {
        int x1 = 5, w1 = 5;
        int y1 = 8 - x1++;
        int z1 = 8 - ++w1;

        System.out.println("=== Pertambahan2 ===");
        System.out.println("Nilai akhir x1: " + x1); 
        System.out.println("Nilai akhir w1: " + w1); 
        System.out.println("Nilai y1: " + y1);       
        System.out.println("Nilai z1: " + z1);       

        int x2 = 5, w2 = 5;
        int y2 = 8 - --x2;
        int z2 = 8 - w2--;

        System.out.println("\n=== Pengurangan2 ===");
        System.out.println("Nilai akhir x2: " + x2); 
        System.out.println("Nilai akhir w2: " + w2); 
        System.out.println("Nilai y2: " + y2);       
        System.out.println("Nilai z2: " + z2);       
    }
}
