/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pratikum08062026;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author LAB-SI-PC
 */
public class cekAngka {
    public static void main(String[] args){
        int a,b;
        Scanner input = new Scanner(System.in);
        try{
            System.out.print("masukan pembilang = ");
            a = input.nextInt();
            System.out.print("masukan penyebut = ");
            b = input.nextInt();
            int hasil = a/b;
            System.out.println("hasil pembagian = ");
        }catch(InputMismatchException e){
            System.out.println("harus input angka pintar");
        }
         catch(ArithmeticException e){
            System.out.println("Tidak boleh ada pembagian dengan 0");
        }finally{
            System.out.println("pengecekan angka sukses");
        }
    }
    
}
