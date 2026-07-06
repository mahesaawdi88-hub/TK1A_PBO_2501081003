/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pratikum08062026;
    
import java.util.Scanner;

public class contohExcepThrow {
    public static void cekUmur(int nilai)throws Exception{
        if(nilai<0){
             throw new Exception("nilai tidak boleh dari 0");
        } else if(nilai>100){
            throw new Exception("nilai maksimum 100");
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try{
        System.out.print("masukan sebuah angka = ");
           int angka = input.nextInt();
           cekUmur(angka);
        }catch(Exception e){
            System.out.println("gaga"+e.getMessage());
        }finally{
            System.out.println("sistem berhasil");
        }
    }
    
}
