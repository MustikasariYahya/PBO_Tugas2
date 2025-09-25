/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Perbandingan;

/**
 *
 * @author musti
 */
public class Perbandingan {
    public static void main(String[] args) {
        int age = 36;

        boolean hasilBanding1 = age < 25;   
        boolean hasilBanding2 = age != 26;  

        System.out.println("=== Hasil Pembanding ===");
        System.out.println("Nilai age: " + age);
        System.out.println("hasilBanding1 (age < 25): " + hasilBanding1);
        System.out.println("hasilBanding2 (age != 26): " + hasilBanding2);
    }
}
