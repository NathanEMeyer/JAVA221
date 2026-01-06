/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vehicletester;

/**
 *
 * @author 17248
 */
public class VehicleTester 
{

    public static void main(String[] args) 
    {
        Vehicle v1 = new Vehicle();
        Vehicle v2 = new Vehicle("subaru","blue",25000.01);
        Vehicle v3 = new Vehicle(v2);
        
        v1.updateInfo(24000.02, "black", "ford");
        
        v1.displayDetails();
        v2.displayDetails();
        v3.displayDetails();
        
        System.out.printf("$%-10.2f",v1.comparePrice(v2));
    }
    
}
