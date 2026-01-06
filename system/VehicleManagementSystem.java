/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vehicle.management.system;

/**
 *
 * @author 17248
 */
public class VehicleManagementSystem 
{

    public static void main(String[] args) 
    {
        Car c1 = new Car("subaru", "white",25000,4);
        Motorcycle m1 = new Motorcycle("yashumi", "black",10000,4);
        
        c1.display();
        m1.display();
        
        Vehicle[] v1= new Vehicle[2];
        v1[0] = new Car("subaru", "white",25000,4);
        v1[1] = new Motorcycle("yashumi", "black",10000,4);
    }
    
}
