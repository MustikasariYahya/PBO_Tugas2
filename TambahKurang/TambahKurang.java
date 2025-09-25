/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package TambahKurang;

/**
 *
 * @author musti
 */
public class TambahKurang {
    public static void main(String[] args) {
        int x1 = 42;
        int y1 = x1++;
        int z1 = ++x1; 

        System.out.println("=== Pertambahan ===");
        System.out.println("Nilai awal x1: 42");
        System.out.println("Nilai akhir x1: " + x1);
        System.out.println("Nilai y1: " + y1);
        System.out.println("Nilai z1: " + z1);

        int x2 = 42;
        int y2 = x2--; 
        int z2 = --x2; 

        System.out.println("\n=== Pengurangan ===");
        System.out.println("Nilai awal x2: 42");
        System.out.println("Nilai akhir x2: " + x2);
        System.out.println("Nilai y2: " + y2);
        System.out.println("Nilai z2: " + z2);
    }
    
}
