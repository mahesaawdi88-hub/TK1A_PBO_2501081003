/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pratikum08062026;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author LAB-SI-PC
 */
public class cekArray {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       int[] angka = {10,20,30,40,50};
       try{
            System.out.print("mau bagi index angka keberapa = ");
            int index = input.nextInt();
            System.out.println("angka pada indeks "+index+" adalah "+angka[index]);
            System.out.print("bagi berapa = ");
            int pembagi = input.nextInt();
            int hasil = angka[index]/pembagi;
            System.out.print("hasil pembagian = "+pembagi);
       }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Index array tidak ada, masukan 0-4");
       }catch(InputMismatchException e){
            System.out.println("Pastikan input berupa angka");
       }catch(ArithmeticException e){
            System.out.println("orang bagi angka rispek la");
       }finally{
            System.out.println("pengecekan angka sukses"+angka);
        }
    }
    
}
