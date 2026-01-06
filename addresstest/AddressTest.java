/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package addresstest;

/**
 *
 * @author 17248
 */
public class AddressTest 
{


    public static void main(String[] args) 
    {
        Address a1 = new Address(123,"fake street", "fake city","PA",12345);
        Address a2 = new Address(124,"fake street",12, "fake city","PA",12345);
        
//        a1.print();
//        System.out.println();
//        a2.print();
        
        if(a1.getZip() == a2.getZip())
            System.out.println(a1.comesBefore(a2));
    }
    
}
