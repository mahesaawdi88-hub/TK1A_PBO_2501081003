/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Quiz;

/**
 *
 * @author Lenovo
 */
public class MainEmployee {
    public static void main(String[] args) {
        
        Employee e = new Employee(2501, "Amiratu", "Dariyah", 5000000);

 
        System.out.println("Data Awal:");
        System.out.println(e.toString());
        
      
        System.out.println("Nama Lengkap   : " + e.getName());

   
        System.out.println("Gaji Setahun   : Rp " + e.getAnnualSalary());

    
        System.out.println("\n--- Mengalami Kenaikan Gaji 10% ---");
        int gajiBaru = e.raiseSalary(10);
        System.out.println("Gaji Baru      : Rp " + gajiBaru);
        
     
        System.out.println("Data Terbaru   : " + e.toString());
    }
}